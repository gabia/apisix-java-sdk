/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

import com.gabiacloud.apisix.plugin.PluginConfiguration;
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
    private String id;

    @Getter
    @Nullable private String name;

    @Getter
    @Nullable private String desc;

    @Getter
    @NonNull private Map<String, String> labels = Collections.emptyMap();

    @Getter
    @Nullable private Integer status;

    @Getter
    @Nullable private Boolean enableWebsocket;

    @Getter
    private int priority;

    @NonNull private Map<String, PluginConfiguration> plugins = Collections.emptyMap();

    @Getter
    @Nullable private String filterFunc;

    @Getter
    @NonNull private List<Object> vars;

    @Getter
    @Nullable private String scriptId;

    @Getter
    @Nullable private String script;

    @Getter
    @Nullable private String serviceId;

    @Getter
    @Nullable private String pluginConfigId;

    @Getter
    @Nullable private String upstreamId;

    @Getter
    @Nullable private Upstream upstream;

    @Getter
    @NonNull private Set<String> hosts = Collections.emptySet();

    @Getter
    @Nullable private String host;

    @Getter
    @Nullable private String uri;

    @Getter
    @NonNull private Set<String> uris = Collections.emptySet();

    @Getter
    @NonNull private Set<String> remoteAddrs = Collections.emptySet();

    @Getter
    @Nullable private String remoteAddr;

    @Getter
    @NonNull private Set<String> methods = Collections.emptySet();

    @Getter
    @Nullable private Timeout timeout;

    @Getter
    @NonNull private ZonedDateTime createTime;

    @Getter
    @NonNull private ZonedDateTime updateTime;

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
