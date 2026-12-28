/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.plugin;

import java.util.List;
import java.util.Map;
import java.util.Set;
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
public final class ProxyRewritePluginConfiguration implements PluginConfiguration {

    @Nullable private final String uri;

    @Nullable private final String method;

    @Nullable private final List<String> regexUri;

    @Nullable private final String host;

    @Nullable private final HeadersConfiguration headers;

    @Nullable private final Boolean useRealRequestUriUnsafe;

    @Override
    public @NonNull String getName() {
        return "proxy-rewrite";
    }

    @Getter
    @Builder
    @ToString
    @AllArgsConstructor(access = AccessLevel.PRIVATE)
    @NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
    public static final class HeadersConfiguration {

        @Nullable private Map<String, String> add;

        @Nullable private Map<String, String> set;

        @Nullable private Set<String> remove;
    }
}
