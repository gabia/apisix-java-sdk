/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.jackson3;

import com.gabiacloud.apisix.component.ErrorMessageResolver;
import java.io.IOException;
import java.io.InputStream;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@AllArgsConstructor
public final class Jackson3ErrorMessageResolver implements ErrorMessageResolver {

    private final ObjectMapper mapper;

    @Override
    public @NonNull String resolve(@NonNull InputStream body) throws IOException {
        JsonNode error;
        try {
            error = mapper.readTree(body);
        } catch (JacksonException e) {
            throw new IOException(e);
        }

        if (error == null) return "Unknown error";
        if (error.has("error_msg")) return error.get("error_msg").asString();
        if (error.has("message")) return error.get("message").asString();
        return "Unknown error";
    }
}
