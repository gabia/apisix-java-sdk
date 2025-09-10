package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.plugin.ResponseRewritePluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class ResponseRewritePluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<ResponseRewritePluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "response-rewrite";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return ResponseRewritePluginConfiguration.class;
    }
}
