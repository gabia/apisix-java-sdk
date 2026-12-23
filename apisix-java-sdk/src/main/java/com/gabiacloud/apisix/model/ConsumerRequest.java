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
import lombok.Singular;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class ConsumerRequest {

    @NonNull private final String username;

    @Nullable private final String groupId;

    @Nullable private final Map<String, PluginConfiguration> plugins;

    @Nullable private final String desc;

    @Singular
    @Nullable private final Map<String, String> labels;

    public static ConsumerRequest.@NonNull ConsumerRequestBuilder from(@NonNull Consumer consumer) {
        return ConsumerRequest.builder()
                .username(consumer.getUsername())
                .labels(consumer.getLabels())
                .groupId(consumer.getGroupId())
                .plugins(consumer.getPlugins())
                .desc(consumer.getDesc());
    }

    public static final class ConsumerRequestBuilder {

        @NonNull private final Map<String, PluginConfiguration> plugins = new HashMap<>();

        @NonNull public ConsumerRequestBuilder plugin(@NonNull PluginConfiguration configuration) {
            plugins.put(configuration.getName(), configuration);
            return this;
        }

        @NonNull public ConsumerRequestBuilder plugins(@NonNull Collection<? extends PluginConfiguration> configurations) {
            for (PluginConfiguration configuration : configurations) {
                plugins.put(configuration.getName(), configuration);
            }
            return this;
        }

        @NonNull public ConsumerRequestBuilder clearPlugins() {
            plugins.clear();
            return this;
        }
    }
}
