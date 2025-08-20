package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.UserurlAuthPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class UserurlAuthPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<UserurlAuthPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "userurl-auth";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return UserurlAuthPluginConfiguration.class;
    }
}
