package com.gabia.cloud.apisix.cloudlog.gateway.spi;

import com.gabia.cloud.apisix.cloudlog.gateway.plugin.ConsumerDispatchPluginConfiguration;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class ConsumerDispatchPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<ConsumerDispatchPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "consumer-dispatch";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return ConsumerDispatchPluginConfiguration.class;
    }
}
