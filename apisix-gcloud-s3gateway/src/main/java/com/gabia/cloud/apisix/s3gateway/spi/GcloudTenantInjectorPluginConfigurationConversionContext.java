package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.GcloudTenantInjectorPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class GcloudTenantInjectorPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<GcloudTenantInjectorPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "gcloud-tenant-injector";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return GcloudTenantInjectorPluginConfiguration.class;
    }
}
