/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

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
public final class GlobalRuleRequest {

    @NonNull private final Map<String, PluginConfiguration> plugins;

    public static GlobalRuleRequest.@NonNull GlobalRuleRequestBuilder from(@NonNull PluginConfig config) {
        return GlobalRuleRequest.builder().plugins(config.getPlugins());
    }

    public static final class GlobalRuleRequestBuilder {

        private final Map<String, PluginConfiguration> plugins = new HashMap<>();

        public GlobalRuleRequest.@NonNull GlobalRuleRequestBuilder plugin(@NonNull PluginConfiguration plugin) {
            plugins.put(plugin.getName(), plugin);
            return this;
        }

        public GlobalRuleRequest.@NonNull GlobalRuleRequestBuilder plugins(
                @NonNull Collection<? extends PluginConfiguration> plugins) {
            for (var plugin : plugins) {
                this.plugins.put(plugin.getName(), plugin);
            }
            return this;
        }

        public GlobalRuleRequest.@NonNull GlobalRuleRequestBuilder clearPlugins() {
            plugins.clear();
            return this;
        }
    }
}
