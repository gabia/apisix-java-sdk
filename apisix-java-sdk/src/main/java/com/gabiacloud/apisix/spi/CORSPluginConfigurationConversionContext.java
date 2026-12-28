/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.CorsPluginConfiguration;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class CORSPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<CorsPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "cors";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return CorsPluginConfiguration.class;
    }
}
