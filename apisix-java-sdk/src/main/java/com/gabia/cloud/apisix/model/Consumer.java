package com.gabia.cloud.apisix.model;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.time.Instant;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@ToString
@NoArgsConstructor(force = true, access = AccessLevel.PRIVATE)
@EqualsAndHashCode(onlyExplicitlyIncluded = true, cacheStrategy = EqualsAndHashCode.CacheStrategy.LAZY)
public final class Consumer implements UserNamed, PluginConfigurable, Labelable, Auditable {

    @Getter
    @NonNull @EqualsAndHashCode.Include
    private String username;

    @Getter
    @Nullable private String groupId;

    @Nullable private Map<String, PluginConfiguration> plugins;

    @Getter
    @Nullable private Map<String, String> labels;

    @Getter
    @Nullable private String desc;

    @Getter
    @NonNull private Instant createTime;

    @Getter
    @NonNull private Instant updateTime;

    @Override
    public @NonNull Collection<PluginConfiguration> getPlugins() {
        return plugins != null ? plugins.values() : Collections.emptyList();
    }

    @Override
    public @Nullable PluginConfiguration getPlugin(@NonNull String name) {
        return plugins != null ? plugins.get(name) : null;
    }

    @Override
    public <T extends PluginConfiguration> @Nullable T getPlugin(@NonNull String name, @NonNull Class<T> clazz) {
        return plugins != null ? clazz.cast(plugins.get(name)) : null;
    }
}
