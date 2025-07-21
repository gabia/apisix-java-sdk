package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.BasicAuthPluginConfiguration;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class BasicAuthPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<BasicAuthPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "basic-auth";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return BasicAuthPluginConfiguration.class;
    }
}
