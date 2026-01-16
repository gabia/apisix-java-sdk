package com.gabia.cloud.apisix.resilience4j;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ApisixRequestProcessor;
import com.gabia.cloud.apisix.component.JacksonNodeBodyHandler;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryConfig;
import java.io.IOException;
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
    public @NonNull HttpResponse<JsonNode> apply(@NonNull ObjectMapper mapper, @NonNull HttpRequest request) {
        return retry.executeSupplier(() -> sendRequest(mapper, request));
    }

    @NonNull private HttpResponse<JsonNode> sendRequest(@NonNull ObjectMapper mapper, @NonNull HttpRequest request) {
        try (var client = clientFactory.get()) {
            return client.send(request, new JacksonNodeBodyHandler(mapper));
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
            @Nullable Consumer<RetryConfig.Builder<HttpResponse<JsonNode>>> configurer,
            @NonNull Supplier<HttpClient> clientFactory) {
        var builder = RetryConfig.<HttpResponse<JsonNode>>custom()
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
