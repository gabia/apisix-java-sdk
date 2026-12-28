/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

import org.jspecify.annotations.NonNull;

public interface UserNamed {

    @NonNull String getUsername();
}
