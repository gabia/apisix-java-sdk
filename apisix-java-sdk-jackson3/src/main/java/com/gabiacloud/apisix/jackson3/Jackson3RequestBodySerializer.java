/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.jackson3;

import com.gabiacloud.apisix.component.RequestBodySerializer;
import java.io.IOException;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import tools.jackson.databind.ObjectMapper;

@AllArgsConstructor
public final class Jackson3RequestBodySerializer implements RequestBodySerializer {

    @NonNull private final ObjectMapper mapper;

    @Override
    public HttpRequest.@NonNull BodyPublisher create(@NonNull Object payload) throws IOException {
        return HttpRequest.BodyPublishers.ofByteArray(mapper.writeValueAsBytes(payload));
    }
}
