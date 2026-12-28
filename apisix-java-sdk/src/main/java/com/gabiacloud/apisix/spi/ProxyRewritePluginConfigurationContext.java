/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.PluginConfiguration;
import com.gabiacloud.apisix.plugin.ProxyRewritePluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class ProxyRewritePluginConfigurationContext
        implements PluginConfigurationConversionContext<ProxyRewritePluginConfiguration> {
    @Override
    public @NonNull String getName() {
        return "proxy-rewrite";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return ProxyRewritePluginConfiguration.class;
    }
}
