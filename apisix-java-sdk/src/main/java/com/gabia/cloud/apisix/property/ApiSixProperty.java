package com.gabia.cloud.apisix.property;

import java.net.URI;
import java.net.http.HttpRequest;
import lombok.Builder;
import lombok.Getter;
import org.jspecify.annotations.NonNull;

@Getter
@Builder
public final class ApiSixProperty {

    @NonNull private final URI host;

    @NonNull private final String apiKey;

    public ApiSixProperty(@NonNull URI host, @NonNull String apiKey) {
        this.host = host;
        this.apiKey = apiKey;
    }

    public HttpRequest.@NonNull Builder newRequest(@NonNull URI uri) {
        return HttpRequest.newBuilder()
                .uri(this.host.resolve(uri))
                .header("Accept", "application/json")
                .header("X-API-KEY", this.apiKey);
    }
}
