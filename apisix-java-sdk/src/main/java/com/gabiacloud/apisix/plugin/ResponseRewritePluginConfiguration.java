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
import lombok.EqualsAndHashCode;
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
@EqualsAndHashCode(cacheStrategy = EqualsAndHashCode.CacheStrategy.LAZY)
public final class ResponseRewritePluginConfiguration implements PluginConfiguration {

    @Nullable private final Integer statusCode;

    @Nullable private final String body;

    @Nullable private final Boolean bodyBase64;

    @Nullable private final HeadersConfiguration headers;

    @Nullable private final List<Object> vars;

    @Nullable private final List<FilterConfiguration> filters;

    @Override
    public @NonNull String getName() {
        return "response-rewrite";
    }

    @Getter
    @Builder
    @ToString
    @AllArgsConstructor(access = AccessLevel.PRIVATE)
    @NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
    @EqualsAndHashCode(cacheStrategy = EqualsAndHashCode.CacheStrategy.LAZY)
    public static final class HeadersConfiguration {

        @Nullable private Map<String, String> add;

        @Nullable private Map<String, String> set;

        @Nullable private Set<String> remove;
    }

    @Getter
    @Builder
    @ToString
    @AllArgsConstructor(access = AccessLevel.PRIVATE)
    @NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
    @EqualsAndHashCode(cacheStrategy = EqualsAndHashCode.CacheStrategy.LAZY)
    public static final class FilterConfiguration {

        @NonNull private final String regex;

        @Nullable private final String scope;

        @NonNull private final String replace;

        @Nullable private final String options;
    }
}
