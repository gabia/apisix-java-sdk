package com.gabia.cloud.apisix.jackson2;

import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.module.SimpleDeserializers;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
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
