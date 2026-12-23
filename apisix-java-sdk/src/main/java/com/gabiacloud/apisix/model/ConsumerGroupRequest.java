/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@Getter
@Builder
@ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class ConsumerGroupRequest {

    @NonNull @JsonInclude(JsonInclude.Include.NON_NULL)
    private Map<String, PluginConfiguration> plugins;

    public static ConsumerGroupRequest.@NonNull ConsumerGroupRequestBuilder from(@NonNull ConsumerGroup group) {
        return ConsumerGroupRequest.builder().plugins(group.getPlugins());
    }

    public static final class ConsumerGroupRequestBuilder {

        private final Map<String, PluginConfiguration> plugins = new HashMap<>();

        @NonNull public ConsumerGroupRequestBuilder plugins(@NonNull Collection<? extends PluginConfiguration> configurations) {
            for (PluginConfiguration configuration : configurations) {
                plugins.put(configuration.getName(), configuration);
            }
            return this;
        }

        @NonNull public ConsumerGroupRequestBuilder plugin(@NonNull PluginConfiguration configuration) {
            plugins.put(configuration.getName(), configuration);
            return this;
        }

        @NonNull public ConsumerGroupRequestBuilder clearPlugins() {
            plugins.clear();
            return this;
        }
    }
}
