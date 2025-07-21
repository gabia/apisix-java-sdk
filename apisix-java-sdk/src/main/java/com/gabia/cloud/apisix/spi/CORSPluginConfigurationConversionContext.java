package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.CorsPluginConfiguration;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class CORSPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<CorsPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "cors";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return CorsPluginConfiguration.class;
    }
}
