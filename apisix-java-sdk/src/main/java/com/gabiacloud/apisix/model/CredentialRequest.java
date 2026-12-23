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
public final class CredentialRequest implements Named {

    @Nullable private final String name;

    @Nullable private final Map<String, PluginConfiguration> plugins;

    @Nullable private final String desc;

    @Singular
    @Nullable private final Map<String, String> labels;

    public static CredentialRequest.@NonNull CredentialRequestBuilder from(@NonNull Credential credential) {
        return CredentialRequest.builder()
                .name(credential.getName())
                .plugins(credential.getPlugins())
                .desc(credential.getDesc())
                .labels(credential.getLabels());
    }

    public static final class CredentialRequestBuilder {

        private final Map<String, PluginConfiguration> plugins = new HashMap<>();

        public @NonNull CredentialRequestBuilder plugin(@NonNull PluginConfiguration configuration) {
            plugins.put(configuration.getName(), configuration);
            return this;
        }

        public @NonNull CredentialRequestBuilder plugins(
                @NonNull Collection<? extends PluginConfiguration> configurations) {
            for (PluginConfiguration configuration : configurations) {
                plugins.put(configuration.getName(), configuration);
            }
            return this;
        }

        public @NonNull CredentialRequestBuilder clearPlugins() {
            plugins.clear();
            return this;
        }
    }
}
