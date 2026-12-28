/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.IpRestrictionPluginConfiguration;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class IpRestrictionPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<IpRestrictionPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "ip-restriction";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return IpRestrictionPluginConfiguration.class;
    }
}
