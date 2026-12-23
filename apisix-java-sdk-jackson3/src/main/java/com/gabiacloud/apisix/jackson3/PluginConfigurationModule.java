/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.jackson3;

import com.gabiacloud.apisix.plugin.PluginConfiguration;
import tools.jackson.core.Version;
import tools.jackson.databind.module.SimpleModule;

public final class PluginConfigurationModule extends SimpleModule {

    public PluginConfigurationModule() {
        super("apisix-jackson3", Version.unknownVersion());
        addDeserializer(PluginConfiguration.class, new PluginConfigurationJsonDeserializer());
    }

    @Override
    public String getModuleName() {
        return "apisix-jackson3";
    }

    @Override
    public Version version() {
        return Version.unknownVersion();
    }
}
