/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.model;

import java.util.Map;
import org.jspecify.annotations.NonNull;

public interface Labelable {

    @NonNull Map<String, String> getLabels();
}
