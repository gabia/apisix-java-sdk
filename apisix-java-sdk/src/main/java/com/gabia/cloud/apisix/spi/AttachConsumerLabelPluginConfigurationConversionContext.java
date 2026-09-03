package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.AttachConsumerLabelPluginConfiguration;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class AttachConsumerLabelPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<AttachConsumerLabelPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "attach-consumer-label";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return AttachConsumerLabelPluginConfiguration.class;
    }
}
