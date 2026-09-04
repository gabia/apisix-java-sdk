package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.S3ProxyAuthRewritePluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class S3ProxyAuthRewritePluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<S3ProxyAuthRewritePluginConfiguration> {
    @Override
    public @NonNull String getName() {
        return "s3-proxy-auth-rewrite";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return S3ProxyAuthRewritePluginConfiguration.class;
    }
}
