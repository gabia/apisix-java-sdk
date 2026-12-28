/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.plugin;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Set;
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
public final class IpRestrictionPluginConfiguration implements PluginConfiguration {

    @Nullable @Singular
    @JsonProperty("whitelist")
    private final Set<String> whitelists;

    @Nullable @Singular
    @JsonProperty("blacklist")
    private final Set<String> blacklists;

    @Nullable private final String message;

    @Nullable private final Integer responseCode;

    @Override
    public @NonNull String getName() {
        return "ip-restriction";
    }
}
