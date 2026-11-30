package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.FaultInjectionPluginConfiguration;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class FaultInjectionPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<FaultInjectionPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "fault-injection";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return FaultInjectionPluginConfiguration.class;
    }
}
