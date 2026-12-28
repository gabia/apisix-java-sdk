/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.component;

import com.gabiacloud.apisix.exception.ApiSixException;
import java.io.IOException;
import java.io.InputStream;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class ApiSixRequestExecutor {

    @NonNull private final ApisixRequestProcessor processor;

    @NonNull private final ErrorMessageResolver errorMessageResolver;

    /**
     *
     * @param request the request to process
     * @throws IOException if the request fails due to IO or interruption
     * @throws ApiSixException if APISIX returns a non-success status code or the processor fails
     * @return the HTTP response, which may have a 404 status code if the resource is not found
     */
    @NonNull public HttpResponse<InputStream> process(@NonNull HttpRequest request) throws IOException {
        HttpResponse<InputStream> response;
        try {
            response = processor.apply(request);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException(e);
        } catch (RuntimeException e) {
            // Resilience4j의 UncheckedIOException 등
            throw new ApiSixException(e);
        }

        // 404는 요청자가 처리하도록
        if (response.statusCode() == 404) return response;

        if (response.statusCode() != 200 && response.statusCode() != 201) {
            String message;
            try (var body = response.body()) {
                message = errorMessageResolver.resolve(body);
            } catch (IOException e) {
                // HTML 502 등 JSON이 아닌 본문
                message = "Unknown error";
            }

            throw new ApiSixException(request.uri(), response.statusCode(), message);
        }

        return response;
    }
}
