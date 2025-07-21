package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.AwsSigv4AuthPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class AwsSigv4AuthPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<AwsSigv4AuthPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "aws-sigv4-auth";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return AwsSigv4AuthPluginConfiguration.class;
    }
}
