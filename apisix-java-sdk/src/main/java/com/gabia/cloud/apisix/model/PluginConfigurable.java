package com.gabia.cloud.apisix.model;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.util.Collection;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public interface PluginConfigurable {

    @NonNull Collection<? extends PluginConfiguration> getPlugins();

    @Nullable PluginConfiguration getPlugin(@NonNull String name);

    <T extends PluginConfiguration> @Nullable T getPlugin(@NonNull String name, @NonNull Class<T> clazz);
}
