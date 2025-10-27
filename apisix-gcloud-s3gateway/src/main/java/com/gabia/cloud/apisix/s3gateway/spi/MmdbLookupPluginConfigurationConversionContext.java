package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.MmdbLookupPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class MmdbLookupPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<MmdbLookupPluginConfiguration> {
    @Override
    public @NonNull String getName() {
        return "mmdb-lookup";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return MmdbLookupPluginConfiguration.class;
    }
}
