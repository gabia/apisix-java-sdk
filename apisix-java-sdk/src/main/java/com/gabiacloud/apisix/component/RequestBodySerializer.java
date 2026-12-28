/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.component;

import java.io.IOException;
import java.net.http.HttpRequest;
import org.jspecify.annotations.NonNull;

public interface RequestBodySerializer {

    HttpRequest.@NonNull BodyPublisher create(@NonNull Object payload) throws IOException;
}
