package com.gabia.cloud.apisix.component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.MissingNode;
import java.io.IOException;
import java.io.InputStream;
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

        return HttpResponse.BodySubscribers.mapping(upstream, this::readTree);
    }

    private JsonNode readTree(InputStream stream) {
        try (stream) {
            var bytes = stream.readAllBytes();
            // 일부 apisix 버전은 404 등 응답에 빈 body를 준다.
            if (bytes.length == 0) return MissingNode.getInstance();

            return mapper.readTree(bytes);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
