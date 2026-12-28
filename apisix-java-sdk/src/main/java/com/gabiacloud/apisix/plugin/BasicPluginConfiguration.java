/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.plugin;

import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@Getter
@ToString
@AllArgsConstructor
public final class BasicPluginConfiguration implements PluginConfiguration {

    @NonNull private final String name;

    @NonNull private final Map<String, Object> properties;
}
