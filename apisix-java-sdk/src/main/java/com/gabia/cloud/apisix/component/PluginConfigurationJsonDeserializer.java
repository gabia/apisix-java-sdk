package com.gabia.cloud.apisix.component;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.gabia.cloud.apisix.plugin.BasicPluginConfiguration;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.ServiceLoader;
import org.jspecify.annotations.NonNull;

public final class PluginConfigurationJsonDeserializer extends JsonDeserializer<PluginConfiguration> {

    @NonNull private final Map<String, PluginConfigurationConversionContext<?>> pluginCtx = new HashMap<>();

    public PluginConfigurationJsonDeserializer() {
        var loaders = ServiceLoader.load(PluginConfigurationConversionContext.class);
        for (var context : loaders) {
            pluginCtx.put(context.getName(), context);
        }
    }

    @Override
    public PluginConfiguration deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {

        var parsingContext = p.getParsingContext();
        var parent = parsingContext.getParent();

        var ctx = pluginCtx.get(parent.getCurrentName());
        if (ctx == null) return new BasicPluginConfiguration(parent.getCurrentName(), p.readValueAs(Map.class));

        return p.readValueAs(ctx.getClazz());
    }
}
