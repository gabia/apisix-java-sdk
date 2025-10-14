package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.LimitCountPluginConfiguration;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class LimitCountPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<LimitCountPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "limit-count";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return LimitCountPluginConfiguration.class;
    }
}
