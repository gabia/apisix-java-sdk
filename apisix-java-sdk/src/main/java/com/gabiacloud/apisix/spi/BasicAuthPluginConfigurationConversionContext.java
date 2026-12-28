/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.BasicAuthPluginConfiguration;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class BasicAuthPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<BasicAuthPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "basic-auth";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return BasicAuthPluginConfiguration.class;
    }
}
