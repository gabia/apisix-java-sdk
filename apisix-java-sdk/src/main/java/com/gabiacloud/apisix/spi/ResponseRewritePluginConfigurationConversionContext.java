/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.PluginConfiguration;
import com.gabiacloud.apisix.plugin.ResponseRewritePluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class ResponseRewritePluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<ResponseRewritePluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "response-rewrite";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return ResponseRewritePluginConfiguration.class;
    }
}
