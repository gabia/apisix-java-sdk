/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.KeyAuthPluginConfiguration;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class KeyAuthPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<KeyAuthPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "key-auth";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return KeyAuthPluginConfiguration.class;
    }
}
