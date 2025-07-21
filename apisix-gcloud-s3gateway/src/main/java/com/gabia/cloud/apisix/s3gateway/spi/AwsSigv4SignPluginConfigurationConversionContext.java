package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.AwsSigv4SignPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class AwsSigv4SignPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<AwsSigv4SignPluginConfiguration> {
    @Override
    public @NonNull String getName() {
        return "aws-sigv4-sign";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return AwsSigv4SignPluginConfiguration.class;
    }
}
