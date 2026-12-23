/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Singular;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class PluginConfigRequest {

    @JsonProperty("desc")
    private final String description;

    @Singular
    @Nullable private final Map<String, String> labels;

    @Nullable private final Map<String, PluginConfiguration> plugins;

    public static PluginConfigRequest.@NonNull PluginConfigRequestBuilder from(@NonNull PluginConfig config) {
        return PluginConfigRequest.builder()
                .description(config.getDescription())
                .labels(config.getLabels())
                .plugins(config.getPlugins());
    }

    public static final class PluginConfigRequestBuilder {

        private final Map<String, PluginConfiguration> plugins = new HashMap<>();

        @NonNull public PluginConfigRequestBuilder plugin(@NonNull PluginConfiguration plugin) {
            plugins.put(plugin.getName(), plugin);
            return this;
        }

        @NonNull public PluginConfigRequestBuilder plugins(@NonNull Collection<? extends PluginConfiguration> plugins) {
            for (var plugin : plugins) {
                this.plugins.put(plugin.getName(), plugin);
            }
            return this;
        }

        @NonNull public PluginConfigRequestBuilder clearPlugins() {
            plugins.clear();
            return this;
        }
    }
}
