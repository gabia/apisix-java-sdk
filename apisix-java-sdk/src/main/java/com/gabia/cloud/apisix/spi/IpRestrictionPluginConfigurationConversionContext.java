package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.IpRestrictionPluginConfiguration;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class IpRestrictionPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<IpRestrictionPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "ip-restriction";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return IpRestrictionPluginConfiguration.class;
    }
}
