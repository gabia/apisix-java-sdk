/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.api;

import com.gabiacloud.apisix.property.ApiSixProperty;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.Optional;
import java.util.regex.Pattern;

/** SDK 모델을 거치지 않고 Admin API 가 돌려주는 저장된 리소스의 원본 JSON 을 읽는다. */
final class StoredResource {

    private final String json;

    private StoredResource(String json) {
        this.json = json;
    }

    static StoredResource read(ApiSixProperty property, String path) {
        return send(
                property.newRequest(URI.create("/apisix/admin/" + path)).GET().build(), path);
    }

    /** SDK 모델의 기본값이 끼어들지 않도록 원본 JSON 으로 리소스를 저장한다. */
    static void write(ApiSixProperty property, String path, String json) {
        send(
                property.newRequest(URI.create("/apisix/admin/" + path))
                        .header("Content-Type", "application/json")
                        .PUT(BodyPublishers.ofString(json))
                        .build(),
                path);
    }

    private static StoredResource send(HttpRequest request, String path) {
        try (var client = HttpClient.newHttpClient()) {
            var response = client.send(request, BodyHandlers.ofString());
            if (response.statusCode() / 100 != 2) {
                throw new IllegalStateException(path + " returned " + response.statusCode() + ": " + response.body());
            }
            return new StoredResource(response.body());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    /** 이름이 {@code key} 인 필드의 값 원문, 저장되지 않았으면 비어 있다. */
    Optional<String> field(String key) {
        var matcher = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*(true|false|-?\\d+)")
                .matcher(json);
        return matcher.find() ? Optional.of(matcher.group(1)) : Optional.empty();
    }
}
