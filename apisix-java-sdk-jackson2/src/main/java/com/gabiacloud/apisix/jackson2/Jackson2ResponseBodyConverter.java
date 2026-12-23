/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.jackson2;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabiacloud.apisix.component.ResponseBodyConverter;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class Jackson2ResponseBodyConverter implements ResponseBodyConverter {

    @NonNull private final ObjectMapper mapper;

    @Override
    public <T> @NonNull T convertValue(@NonNull InputStream payload, @NonNull Class<T> clazz) throws IOException {
        var value = mapper.readTree(payload).get("value");
        return mapper.treeToValue(value, clazz);
    }

    @Override
    public <T> @NonNull List<T> convertList(@NonNull InputStream payload, @NonNull Class<T> clazz) throws IOException {
        var list = mapper.readTree(payload).get("list");
        if (list == null || list.isObject()) return List.of();

        var result = new ArrayList<T>();
        for (var item : list) {
            result.add(mapper.treeToValue(item.get("value"), clazz));
        }

        return result;
    }
}
