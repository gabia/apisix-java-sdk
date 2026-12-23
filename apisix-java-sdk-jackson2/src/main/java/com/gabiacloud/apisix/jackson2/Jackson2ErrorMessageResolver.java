/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.jackson2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabiacloud.apisix.component.ErrorMessageResolver;
import java.io.IOException;
import java.io.InputStream;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class Jackson2ErrorMessageResolver implements ErrorMessageResolver {

    @NonNull private final ObjectMapper mapper;

    @Override
    public @NonNull String resolve(@NonNull InputStream body) throws IOException {
        JsonNode error = mapper.readTree(body);
        if (error == null) return "Unknown error";
        if (error.has("error_msg")) return error.get("error_msg").asText();
        if (error.has("message")) return error.get("message").asText();
        return "Unknown error";
    }
}
