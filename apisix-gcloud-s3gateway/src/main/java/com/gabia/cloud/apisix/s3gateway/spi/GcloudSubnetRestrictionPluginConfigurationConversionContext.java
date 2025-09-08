package com.gabia.cloud.apisix.s3gateway.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import com.gabia.cloud.apisix.s3gateway.plugin.GcloudSubnetRestrictionPluginConfiguration;
import com.gabia.cloud.apisix.spi.PluginConfigurationConversionContext;
import org.jspecify.annotations.NonNull;

public final class GcloudSubnetRestrictionPluginConfigurationConversionContext
        implements PluginConfigurationConversionContext<GcloudSubnetRestrictionPluginConfiguration> {
    @Override
    public @NonNull String getName() {
        return "gcloud-subnet-restriction";
    }

    @Override
    public Class<? extends PluginConfiguration> getClazz() {
        return GcloudSubnetRestrictionPluginConfiguration.class;
    }
}
