package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.S3MetricPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public class S3MetricPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<S3MetricPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "s3-metrics";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return S3MetricPluginConfiguration.class;
    }
}
