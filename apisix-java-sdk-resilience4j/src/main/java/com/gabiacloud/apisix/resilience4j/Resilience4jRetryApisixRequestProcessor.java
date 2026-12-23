/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.resilience4j;

import com.gabiacloud.apisix.component.ApisixRequestProcessor;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryConfig;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.function.Consumer;
import java.util.function.Supplier;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class Resilience4jRetryApisixRequestProcessor implements ApisixRequestProcessor {

    @NonNull private final Retry retry;

    @NonNull private final Supplier<@NonNull HttpClient> clientFactory;

    @Override
    public @NonNull HttpResponse<InputStream> apply(@NonNull HttpRequest request) {
        return retry.executeSupplier(() -> sendRequest(request));
    }

    @NonNull private HttpResponse<InputStream> sendRequest(@NonNull HttpRequest request) {
        try (var client = clientFactory.get()) {
            // client.close()가 본문 수신 완료를 기다리므로 ofInputStream()은 큰 응답에서 멈춘다. 본문을 먼저 다 받는다.
            return client.send(
                    request,
                    info -> HttpResponse.BodySubscribers.mapping(
                            HttpResponse.BodySubscribers.ofByteArray(), ByteArrayInputStream::new));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new HttpClientInterruptedException(e);
        }
    }

    @NonNull public static Resilience4jRetryApisixRequestProcessor of(@NonNull Supplier<HttpClient> clientFactory) {
        return of(null, clientFactory);
    }

    @NonNull public static Resilience4jRetryApisixRequestProcessor of(
            @Nullable Consumer<RetryConfig.Builder<HttpResponse<InputStream>>> configurer,
            @NonNull Supplier<HttpClient> clientFactory) {
        var builder = RetryConfig.<HttpResponse<InputStream>>custom()
                .ignoreExceptions(HttpClientInterruptedException.class)
                .retryExceptions(RuntimeException.class);

        if (configurer != null) {
            configurer.accept(builder);
        }

        var retry = Retry.of(Resilience4jRetryApisixRequestProcessor.class.getName(), builder.build());
        return new Resilience4jRetryApisixRequestProcessor(retry, clientFactory);
    }

    @NonNull public static Resilience4jRetryApisixRequestProcessor ofDefault() {
        return of((builder) -> builder.maxAttempts(3).waitDuration(Duration.ofMillis(500)), HttpClient::newHttpClient);
    }
}
