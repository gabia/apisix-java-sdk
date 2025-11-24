package com.gabia.cloud.apisix.component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.exception.ApiSixException;
import java.io.IOException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class ApiSixRequestExecutor {

    @NonNull private final ObjectMapper mapper;

    @NonNull private final ApisixRequestProcessor processor;

    /**
     *
     * @param request the request to process
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return the HTTP response, which may have a 404 status code if the resource is not found
     */
    @NonNull public HttpResponse<JsonNode> process(@NonNull HttpRequest request) {
        HttpResponse<JsonNode> response;
        try {
            response = processor.apply(mapper, request);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiSixException(e);
        } catch (IOException | RuntimeException e) {
            throw new ApiSixException(e);
        }

        // 404는 요청자가 처리하도록
        if (response.statusCode() == 404) return response;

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
