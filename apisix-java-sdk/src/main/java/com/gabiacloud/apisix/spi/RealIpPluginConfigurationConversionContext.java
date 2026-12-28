/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.PluginConfiguration;
import com.gabiacloud.apisix.plugin.RealIpPluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class RealIpPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<RealIpPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "real-ip";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return RealIpPluginConfiguration.class;
    }
}
