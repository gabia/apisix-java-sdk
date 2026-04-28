package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.GabiacloudConsumerDispatchPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class GabiacloudConsumerDispatchPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<GabiacloudConsumerDispatchPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "gabiacloud_consumer_dispatch";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return GabiacloudConsumerDispatchPluginConfiguration.class;
    }
}
