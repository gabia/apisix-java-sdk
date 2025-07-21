package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.CcUriRewritePluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class CcUriRewritePluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<CcUriRewritePluginConfiguration> {
    @Override
    public @NonNull String getName() {
        return "cc-uri-rewrite";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return CcUriRewritePluginConfiguration.class;
    }
}
