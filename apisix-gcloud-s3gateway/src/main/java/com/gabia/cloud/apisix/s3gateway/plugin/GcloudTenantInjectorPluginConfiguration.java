package com.gabia.cloud.apisix.s3gateway.plugin;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@Getter
@Builder
@ToString
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class GcloudTenantInjectorPluginConfiguration implements PluginConfiguration {

    @NonNull private String tenantId;

    @NonNull private String tenantUserName;

    @Override
    public @NonNull String getName() {
        return "gcloud-tenant-injector";
    }
}
