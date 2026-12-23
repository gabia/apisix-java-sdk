/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.resilience4j;

import java.util.Objects;

public final class HttpClientInterruptedException extends RuntimeException {

    public HttpClientInterruptedException(String message, InterruptedException cause) {
        super(message, Objects.requireNonNull(cause));
    }

    public HttpClientInterruptedException(InterruptedException cause) {
        super(Objects.requireNonNull(cause));
    }

    @Override
    public InterruptedException getCause() {
        return (InterruptedException) super.getCause();
    }
}
