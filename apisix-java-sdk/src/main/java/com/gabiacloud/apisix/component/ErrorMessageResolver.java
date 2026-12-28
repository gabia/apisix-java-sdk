/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.component;

import java.io.IOException;
import java.io.InputStream;
import org.jspecify.annotations.NonNull;

public interface ErrorMessageResolver {

    @NonNull String resolve(@NonNull InputStream body) throws IOException;
}
