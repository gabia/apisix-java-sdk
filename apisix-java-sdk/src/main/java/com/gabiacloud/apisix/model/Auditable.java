/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

import java.time.ZonedDateTime;
import org.jspecify.annotations.NonNull;

public interface Auditable {

    @NonNull ZonedDateTime getCreateTime();

    @NonNull ZonedDateTime getUpdateTime();
}
