package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.IpRestrictionsPluginConfiguration;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class IpRestrictionsPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<IpRestrictionsPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "ip-restrictions";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return IpRestrictionsPluginConfiguration.class;
    }
}
