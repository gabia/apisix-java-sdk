/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.plugin;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
public final class CorsPluginConfiguration implements PluginConfiguration {

    @Nullable private final String allowOrigins;

    @Nullable private final String allowMethods;

    // APISIX defaults to "*" when allow_headers is omitted.
    @Nullable @JsonInclude(JsonInclude.Include.NON_NULL)
    private final String allowHeaders;

    @Nullable private final String exposeHeaders;

    @Nullable private final Integer maxAge;

    @Nullable private final Boolean allowCredential;

    @Nullable private final List<String> allowOriginsByRegex;

    @Nullable private final List<String> allowOriginsByMetadata;

    @Override
    public @NonNull String getName() {
        return "cors";
    }
}
