/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.AttachConsumerLabelPluginConfiguration;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class AttachConsumerLabelPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<AttachConsumerLabelPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "attach-consumer-label";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return AttachConsumerLabelPluginConfiguration.class;
    }
}
