package com.gabia.cloud.apisix.component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.exception.ApiSixException;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.NoSuchElementException;
import java.util.function.Supplier;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class ApiSixRequestExecutor {

    @NonNull private final ObjectMapper mapper;

    @NonNull private final Supplier<HttpClient> clientFactory;

    /**
     *
     * @param request the request to process
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @throws NoSuchElementException if the resource is not found (404)
     * @return
     */
    @NonNull public HttpResponse<JsonNode> process(@NonNull HttpRequest request) {
        HttpResponse<JsonNode> response;
        try (var client = clientFactory.get()) {
            response = client.send(request, new JacksonNodeBodyHandler(mapper));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiSixException(e);
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        if (response.statusCode() == 404) throw new NoSuchElementException("Resource not found: " + request.uri());

        if (response.statusCode() != 200 && response.statusCode() != 201) {
            String message;

            var error = response.body();
            if (error.has("error_msg")) message = error.get("error_msg").asText();
            else if (error.has("message")) message = error.get("message").asText();
            else message = "Unknown error";

            throw new ApiSixException(request.uri(), response.statusCode(), message);
        }

        return response;
    }
}
