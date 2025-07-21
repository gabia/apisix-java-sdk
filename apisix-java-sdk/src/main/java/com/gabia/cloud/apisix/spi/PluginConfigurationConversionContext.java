package com.gabia.cloud.apisix.spi;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import org.jspecify.annotations.NonNull;

public interface PluginConfigurationConversionContext<T> {

    @NonNull String getName();

    Class<? extends PluginConfiguration> getClazz();
}
