/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.component;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.function.Supplier;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class DefaultApisixRequestProcessor implements ApisixRequestProcessor {

    @NonNull private final Supplier<HttpClient> clientFactory;

    @Override
    public @NonNull HttpResponse<InputStream> apply(@NonNull HttpRequest request)
            throws IOException, InterruptedException {
        try (var client = clientFactory.get()) {
            // client.close()가 본문 수신 완료를 기다리므로 ofInputStream()은 큰 응답에서 멈춘다. 본문을 먼저 다 받는다.
            return client.send(
                    request,
                    info -> HttpResponse.BodySubscribers.mapping(
                            HttpResponse.BodySubscribers.ofByteArray(), ByteArrayInputStream::new));
        }
    }
}
