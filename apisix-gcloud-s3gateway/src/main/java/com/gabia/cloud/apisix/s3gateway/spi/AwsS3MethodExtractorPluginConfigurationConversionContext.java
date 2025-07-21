package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.AwsS3MethodExtractorPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class AwsS3MethodExtractorPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<AwsS3MethodExtractorPluginConfiguration> {
    @Override
    public @NonNull String getName() {
        return "aws-s3-method-extractor";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return AwsS3MethodExtractorPluginConfiguration.class;
    }
}
