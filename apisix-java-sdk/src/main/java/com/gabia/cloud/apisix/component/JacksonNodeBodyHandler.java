package com.gabia.cloud.apisix.component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.http.HttpResponse;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class JacksonNodeBodyHandler implements HttpResponse.BodyHandler<JsonNode> {

    @NonNull private final ObjectMapper mapper;

    @Override
    public HttpResponse.BodySubscriber<JsonNode> apply(HttpResponse.ResponseInfo responseInfo) {
        var upstream = HttpResponse.BodySubscribers.ofInputStream();

        return HttpResponse.BodySubscribers.mapping(upstream, str -> {
            try {
                return mapper.readTree(str);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        });
    }
}
