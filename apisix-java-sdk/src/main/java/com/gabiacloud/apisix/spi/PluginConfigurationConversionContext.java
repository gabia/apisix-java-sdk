/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spi;

import com.gabiacloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public interface PluginConfigurationConversionContext<T> {

    @NonNull String getName();

    Class<? extends PluginConfiguration> getClazz();
}
