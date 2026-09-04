package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.CloudS3UriRewritePluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class CloudS3UriRewritePluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<CloudS3UriRewritePluginConfiguration> {
    @Override
    public @NonNull String getName() {
        return "cloud-s3-uri-rewrite";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return CloudS3UriRewritePluginConfiguration.class;
    }
}
