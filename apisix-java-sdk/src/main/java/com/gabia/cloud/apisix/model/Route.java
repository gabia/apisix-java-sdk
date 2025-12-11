package com.gabia.cloud.apisix.model;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
public final class Route implements Identifiable, PluginConfigurable, Labelable, Auditable {

    @Getter
    @NonNull @EqualsAndHashCode.Include
    private final String id;

    @Getter
    @Nullable private final String name;

    @Getter
    @Nullable private final String desc;

    @Getter
    @NonNull private final Map<String, String> labels = Collections.emptyMap();

    @Getter
    private final int status;

    @Getter
    private final boolean enableWebsocket;

    @Getter
    private final int priority;

    @NonNull private final Map<String, PluginConfiguration> plugins = Collections.emptyMap();

    @Getter
    @Nullable private final String filterFunc;

    @Getter
    @NonNull private final List<Object> vars;

    @Getter
    @Nullable private final String scriptId;

    @Getter
    @Nullable private final String script;

    @Getter
    @Nullable private final String serviceId;

    @Getter
    @Nullable private final String pluginConfigId;

    @Getter
    @Nullable private final String upstreamId;

    @Getter
    @Nullable private final Upstream upstream;

    @Getter
    @NonNull private final Set<String> hosts = Collections.emptySet();

    @Getter
    @Nullable private final String host;

    @Getter
    @Nullable private final String uri;

    @Getter
    @NonNull private final Set<String> uris = Collections.emptySet();

    @Getter
    @NonNull private final Set<String> remoteAddrs = Collections.emptySet();

    @Getter
    @Nullable private final String remoteAddr;

    @Getter
    @NonNull private final Set<String> methods = Collections.emptySet();

    @Getter
    @Nullable private final Timeout timeout;

    @Getter
    @NonNull private final ZonedDateTime createTime;

    @Getter
    @NonNull private final ZonedDateTime updateTime;

    @Override
    public @NonNull Collection<? extends PluginConfiguration> getPlugins() {
        return plugins.values();
    }

    @Override
    public @Nullable PluginConfiguration getPlugin(@NonNull String name) {
        return plugins.get(name);
    }

    @Override
    public @Nullable <T extends PluginConfiguration> T getPlugin(@NonNull String name, @NonNull Class<T> clazz) {
        return clazz.cast(plugins.get(name));
    }
}
