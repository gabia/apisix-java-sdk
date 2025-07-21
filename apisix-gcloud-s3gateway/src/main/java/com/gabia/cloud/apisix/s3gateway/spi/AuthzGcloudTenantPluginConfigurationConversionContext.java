package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.AuthzGcloudTenantPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class AuthzGcloudTenantPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<AuthzGcloudTenantPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "authz-gcloud-tenant";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return AuthzGcloudTenantPluginConfiguration.class;
    }
}
