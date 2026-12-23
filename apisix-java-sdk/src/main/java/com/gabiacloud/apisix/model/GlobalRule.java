/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

import com.gabiacloud.apisix.plugin.PluginConfiguration;
import java.time.ZonedDateTime;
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
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@EqualsAndHashCode(cacheStrategy = EqualsAndHashCode.CacheStrategy.LAZY, onlyExplicitlyIncluded = true)
public final class GlobalRule implements Identifiable, PluginConfigurable, Auditable {

    @Getter
    @EqualsAndHashCode.Include
    @NonNull private String id;

    @NonNull private Map<String, PluginConfiguration> plugins = Collections.emptyMap();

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
