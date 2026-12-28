/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.util;

import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class QueryStringUtil {

    @NonNull public static URI addQueryString(@NonNull URI uri, @NonNull Map<String, String> params) {
        var queryPairs = parseQuery(uri.getQuery());
        queryPairs.putAll(params);

        var builder = new StringBuilder(uri.toString().split("\\?")[0]);
        var queryString = String.join(
                "&",
                queryPairs.entrySet().stream()
                        .map(m -> m.getKey() + "=" + m.getValue())
                        .toList());

        builder.append("?").append(queryString);

        return URI.create(builder.toString());
    }

    @NonNull private static Map<String, String> parseQuery(@Nullable String query) {
        var queryPairs = new HashMap<String, String>();
        if (query != null && !query.isBlank()) {
            String[] pairs = query.split("&");
            for (String pair : pairs) {
                String[] keyValue = pair.split("=", 2);
                String key = URLEncoder.encode(keyValue[0], StandardCharsets.UTF_8);
                String value = keyValue.length > 1 ? URLEncoder.encode(keyValue[1], StandardCharsets.UTF_8) : "";
                queryPairs.put(key, value);
            }
        }
        return queryPairs;
    }
}
