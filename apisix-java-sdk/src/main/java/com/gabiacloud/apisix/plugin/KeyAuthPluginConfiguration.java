/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.plugin;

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
public final class KeyAuthPluginConfiguration implements PluginConfiguration {

    @ToString.Exclude
    @Nullable private final String key;

    @Nullable private final String header;

    @Nullable private final String query;

    @Nullable private final Boolean hideCredentials;

    @Override
    public @NonNull String getName() {
        return "key-auth";
    }
}
