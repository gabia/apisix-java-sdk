/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.plugin;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Singular;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
public final class LimitCountPluginConfiguration implements PluginConfiguration {

    private final int count;

    private final int timeWindow;

    @Nullable private final String keyType;

    @Nullable private final String key;

    @Nullable private final Integer rejectedCode;

    @Nullable private final String rejectedMsg;

    @Nullable private final String policy;

    @Nullable private final Boolean allowDegradation;

    @Nullable private final Boolean showLimitQuotaHeader;

    @Nullable private final String group;

    @Nullable private final String redisHost;

    @Nullable private final Integer redisPort;

    @Nullable private final String redisUsername;

    @Nullable private final String redisPassword;

    @Nullable private final Boolean redisSsl;

    @Nullable private final Boolean redisSslVerify;

    @Nullable private final Integer redisDatabase;

    @Nullable private final Integer redisTimeout;

    @Nullable @Singular
    private final List<String> redisClusterNodes;

    @Nullable private final String redisClusterName;

    @Nullable private final Boolean redisClusterSsl;

    @Nullable private final Boolean redisClusterSslVerify;

    @Override
    public @NonNull String getName() {
        return "limit-count";
    }
}
