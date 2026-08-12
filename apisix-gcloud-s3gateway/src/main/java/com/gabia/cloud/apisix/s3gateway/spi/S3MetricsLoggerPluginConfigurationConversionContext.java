package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.S3MetricsLoggerPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public class S3MetricsLoggerPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<S3MetricsLoggerPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "s3-metrics-logger";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return S3MetricsLoggerPluginConfiguration.class;
    }
}
