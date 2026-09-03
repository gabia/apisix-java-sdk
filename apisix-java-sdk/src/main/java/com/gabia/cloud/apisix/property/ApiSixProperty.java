package com.gabia.cloud.apisix.property;

import java.net.URI;
import java.net.http.HttpRequest;
import java.time.Duration;
import lombok.Builder;
import lombok.Getter;
import org.jspecify.annotations.NonNull;

@Getter
public final class ApiSixProperty {

    public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    @NonNull private final URI host;

    @NonNull private final String apiKey;

    @NonNull private final Duration timeout;

    public ApiSixProperty(@NonNull URI host, @NonNull String apiKey) {
        this(host, apiKey, DEFAULT_TIMEOUT);
    }

    @Builder
    public ApiSixProperty(@NonNull URI host, @NonNull String apiKey, @NonNull Duration timeout) {
        this.host = host;
        this.apiKey = apiKey;
        this.timeout = timeout;
    }

    public HttpRequest.@NonNull Builder newRequest(@NonNull URI uri) {
        return HttpRequest.newBuilder()
                .uri(this.host.resolve(uri))
                .header("Accept", "application/json")
                .header("X-API-KEY", this.apiKey)
                .timeout(this.timeout);
    }
}
