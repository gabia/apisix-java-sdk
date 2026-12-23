/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.LimitCountPluginConfiguration;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class LimitCountPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<LimitCountPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "limit-count";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return LimitCountPluginConfiguration.class;
    }
}
