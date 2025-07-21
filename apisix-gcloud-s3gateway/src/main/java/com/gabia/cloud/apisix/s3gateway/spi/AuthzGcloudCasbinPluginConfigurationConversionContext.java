package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.AuthzGcloudCasbinPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class AuthzGcloudCasbinPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<AuthzGcloudCasbinPluginConfiguration> {

    @Override
    public @NonNull String getName() {
        return "authz-gcloud-casbin";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return AuthzGcloudCasbinPluginConfiguration.class;
    }
}
