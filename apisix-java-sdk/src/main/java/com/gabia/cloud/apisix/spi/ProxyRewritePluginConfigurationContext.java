package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.plugin.ProxyRewritePluginConfiguration;
import org.jspecify.annotations.NonNull;

public final class ProxyRewritePluginConfigurationContext
        implements PluginConfigurationConversionContext<ProxyRewritePluginConfiguration> {
    @Override
    public @NonNull String getName() {
        return "proxy-rewrite";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return ProxyRewritePluginConfiguration.class;
    }
}
