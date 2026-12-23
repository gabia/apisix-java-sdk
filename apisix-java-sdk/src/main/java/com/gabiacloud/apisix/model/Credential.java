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
@NoArgsConstructor(force = true, access = AccessLevel.PRIVATE)
@EqualsAndHashCode(onlyExplicitlyIncluded = true, cacheStrategy = EqualsAndHashCode.CacheStrategy.LAZY)
public final class Credential implements Identifiable, PluginConfigurable, Labelable, Auditable {

    @Getter
    @NonNull @EqualsAndHashCode.Include
    private final String id;

    @Getter
    @Nullable private final String name;

    @NonNull private final Map<String, PluginConfiguration> plugins = Collections.emptyMap();

    @Getter
    @Nullable private final String desc;

    @Getter
    @NonNull private final Map<String, String> labels = Collections.emptyMap();

    @Getter
    @NonNull private final ZonedDateTime createTime;

    @Getter
    @NonNull private final ZonedDateTime updateTime;

    public @NonNull Collection<PluginConfiguration> getPlugins() {
        return plugins.values();
    }

    public @Nullable PluginConfiguration getPlugin(@NonNull String name) {
        return plugins.get(name);
    }

    @Override
    public <T extends PluginConfiguration> @Nullable T getPlugin(@NonNull String name, @NonNull Class<T> clazz) {
        return clazz.cast(plugins.get(name));
    }
}
