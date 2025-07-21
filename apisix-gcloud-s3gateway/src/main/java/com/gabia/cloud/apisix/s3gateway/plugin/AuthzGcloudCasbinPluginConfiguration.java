package com.gabia.cloud.apisix.s3gateway.plugin;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@ToString
public final class AuthzGcloudCasbinPluginConfiguration implements PluginConfiguration {

    @Override
    @NonNull public String getName() {
        return "authz-gcloud-casbin";
    }
}
