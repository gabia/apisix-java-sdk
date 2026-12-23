/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.jackson2;

import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.module.SimpleDeserializers;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import java.util.Map;

public final class PluginConfigurationModule extends Module {

    @Override
    public String getModuleName() {
        return "apisix-jackson2";
    }

    @Override
    public Version version() {
        return Version.unknownVersion();
    }

    @Override
    public void setupModule(SetupContext context) {
        context.addDeserializers(
                new SimpleDeserializers(Map.of(PluginConfiguration.class, new PluginConfigurationJsonDeserializer())));
    }
}
