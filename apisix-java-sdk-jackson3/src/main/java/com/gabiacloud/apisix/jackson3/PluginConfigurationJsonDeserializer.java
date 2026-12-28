/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.jackson3;

import com.gabiacloud.apisix.plugin.BasicPluginConfiguration;
import com.gabiacloud.apisix.plugin.PluginConfiguration;
import com.gabiacloud.apisix.spi.PluginConfigurationConversionContext;
import java.util.HashMap;
import java.util.Map;
import java.util.ServiceLoader;
import org.jspecify.annotations.NonNull;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;

public final class PluginConfigurationJsonDeserializer extends ValueDeserializer<PluginConfiguration> {

    @NonNull private final Map<String, PluginConfigurationConversionContext<?>> pluginCtx = new HashMap<>();

    public PluginConfigurationJsonDeserializer() {
        var loaders = ServiceLoader.load(PluginConfigurationConversionContext.class);
        for (var context : loaders) {
            pluginCtx.put(context.getName(), context);
        }
    }

    @Override
    public PluginConfiguration deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
        var parsingContext = p.streamReadContext();
        var parent = parsingContext.getParent();

        var ctx = pluginCtx.get(parent.currentName());
        if (ctx == null) return new BasicPluginConfiguration(parent.currentName(), p.readValueAs(Map.class));

        return p.readValueAs(ctx.getClazz());
    }
}
