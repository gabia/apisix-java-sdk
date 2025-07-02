package com.gabia.cloud.apisix.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.ConsumerRequest;
import com.gabia.cloud.apisix.model.ConsumerResponse;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import org.jspecify.annotations.NonNull;

public final class ConsumerApiClient {

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ObjectMapper mapper;

    public ConsumerApiClient(@NonNull ApiSixProperty properties, @NonNull ObjectMapper mapper) {
        this.properties = properties;
        this.mapper = mapper;

        this.mapper.registerModule(new JavaTimeModule());
        this.mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        this.mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
    }

    public ConsumerApiClient(@NonNull ApiSixProperty properties) {
        this(properties, new ObjectMapper());
    }

    @NonNull public List<ConsumerResponse> getAll() {
        var uri = buildRequestURI("/apisix/admin/consumers");
        var request = HttpRequest.newBuilder(uri)
                .header("X-API-KEY", properties.getApikey())
                .GET()
                .build();

        HttpResponse<InputStream> response;
        try (var client = HttpClient.newHttpClient()) {
            response = client.send(request, HttpResponse.BodyHandlers.ofInputStream());
        } catch (IOException e) {
            throw new ApiSixException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiSixException(e);
        }

        JsonNode rawBody;
        try {
            rawBody = mapper.readTree(response.body());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        if (response.statusCode() != 200) {
            var message = "Unknown error occurred";
            if (rawBody.has("error_msg")) {
                message = rawBody.get("error_msg").asText();
            } else if (rawBody.has("message")) {
                message = rawBody.get("message").asText();
            }

            throw new ApiSixException(message);
        }

        var list = rawBody.get("list");
        assert list != null;

        List<ConsumerResponse> result = new ArrayList<>();
        for (JsonNode item : list) {
            var value = item.get("value");
            assert value != null;

            var consumerResponse = mapper.convertValue(value, ConsumerResponse.class);
            result.add(consumerResponse);
        }

        return result;
    }

    @NonNull public ConsumerResponse getById(@NonNull String username) {
        var uri = buildRequestURI(String.format("/apisix/admin/consumers/%s", username));
        var request = HttpRequest.newBuilder(uri)
                .header("X-API-KEY", properties.getApikey())
                .GET()
                .build();

        HttpResponse<InputStream> response;
        try (var client = HttpClient.newHttpClient()) {
            response = client.send(request, HttpResponse.BodyHandlers.ofInputStream());
        } catch (IOException e) {
            throw new ApiSixException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiSixException(e);
        }

        JsonNode rawBody;
        try {
            rawBody = mapper.readTree(response.body());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        if (response.statusCode() != 200) {
            var message = "Unknown error occurred";
            if (rawBody.has("error_msg")) {
                message = rawBody.get("error_msg").asText();
            } else if (rawBody.has("message")) {
                message = rawBody.get("message").asText();
            }

            throw new ApiSixException(message);
        }

        var value = rawBody.get("value");
        assert value != null;

        return mapper.convertValue(value, ConsumerResponse.class);
    }

    public void create(@NonNull ConsumerRequest consumer) {
        var uri = buildRequestURI("/apisix/admin/consumers");

        byte[] body;
        try {
            body = mapper.writeValueAsBytes(consumer);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        var request = HttpRequest.newBuilder(uri)
                .header("X-API-KEY", properties.getApikey())
                .PUT(HttpRequest.BodyPublishers.ofByteArray(body))
                .build();

        HttpResponse<InputStream> response;
        try (var client = HttpClient.newHttpClient()) {
            response = client.send(request, HttpResponse.BodyHandlers.ofInputStream());
        } catch (IOException e) {
            throw new ApiSixException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiSixException(e);
        }

        JsonNode rawBody;
        try {
            rawBody = mapper.readTree(response.body());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        if (response.statusCode() != 200 && response.statusCode() != 201) {
            var message = "Unknown error occurred";
            if (rawBody.has("error_msg")) {
                message = rawBody.get("error_msg").asText();
            } else if (rawBody.has("message")) {
                message = rawBody.get("message").asText();
            }

            throw new ApiSixException(message);
        }
    }

    public void delete(@NonNull String username) {
        var uri = buildRequestURI(String.format("/apisix/admin/consumers/%s", username));
        var request = HttpRequest.newBuilder(uri)
                .header("X-API-KEY", properties.getApikey())
                .DELETE()
                .build();

        HttpResponse<InputStream> response;
        try (var client = HttpClient.newHttpClient()) {
            response = client.send(request, HttpResponse.BodyHandlers.ofInputStream());
        } catch (IOException e) {
            throw new ApiSixException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiSixException(e);
        }

        JsonNode rawBody;
        try {
            rawBody = mapper.readTree(response.body());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        if (response.statusCode() != 200) {
            var message = "Unknown error occurred";
            if (rawBody.has("error_msg")) {
                message = rawBody.get("error_msg").asText();
            } else if (rawBody.has("message")) {
                message = rawBody.get("message").asText();
            }

            throw new ApiSixException(message);
        }
    }

    @NonNull private URI buildRequestURI(String path) {
        var scheme = properties.isSslEnabled() ? "https" : "http";
        return URI.create(String.format("%s://%s%s", scheme, properties.getHost(), path));
    }
}
