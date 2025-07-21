package com.gabia.cloud.apisix.model;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.time.Instant;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@ToString
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Service implements Identifiable, PluginConfigurable, Labelable, Auditable {

    @Getter
    @Nullable private String id;

    @Nullable private Map<String, PluginConfiguration> plugins;

    @Getter
    @Nullable private Upstream upstream;

    @Getter
    @Nullable private String upstreamId;

    @Getter
    @Nullable private String name;

    @Getter
    @Nullable private String desc;

    @Getter
    @Nullable private Map<String, String> labels;

    @Getter
    @Nullable private Boolean enableWebsocket;

    @Getter
    @Nullable private List<String> hosts;

    @Getter
    @NonNull private Instant createTime;

    @Getter
    @NonNull private Instant updateTime;

    @Override
    public @NonNull Collection<? extends PluginConfiguration> getPlugins() {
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
