package com.gabia.cloud.apisix.component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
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
    public @NonNull HttpResponse<JsonNode> apply(@NonNull ObjectMapper mapper, @NonNull HttpRequest request)
            throws IOException, InterruptedException {
        try (var client = clientFactory.get()) {
            return client.send(request, new JacksonNodeBodyHandler(mapper));
        }
    }
}
