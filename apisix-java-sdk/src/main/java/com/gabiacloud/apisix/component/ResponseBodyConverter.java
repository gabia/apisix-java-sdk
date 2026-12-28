/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.component;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.jspecify.annotations.NonNull;

public interface ResponseBodyConverter {

    <T> @NonNull T convertValue(@NonNull InputStream payload, @NonNull Class<T> clazz) throws IOException;

    <T> @NonNull List<T> convertList(@NonNull InputStream payload, @NonNull Class<T> clazz) throws IOException;
}
