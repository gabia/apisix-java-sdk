package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.plugin.RealIpPluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class RealIpPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<RealIpPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "real-ip";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return RealIpPluginConfiguration.class;
    }
}
