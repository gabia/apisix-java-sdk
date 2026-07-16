package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.KeyAuthPluginConfiguration;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class KeyAuthPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<KeyAuthPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "key-auth";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return KeyAuthPluginConfiguration.class;
    }
}
