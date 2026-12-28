/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.FaultInjectionPluginConfiguration;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class FaultInjectionPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<FaultInjectionPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "fault-injection";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return FaultInjectionPluginConfiguration.class;
    }
}
