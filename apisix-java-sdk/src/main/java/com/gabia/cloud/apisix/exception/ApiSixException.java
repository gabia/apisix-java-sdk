package com.gabia.cloud.apisix.exception;

import java.net.URI;
import lombok.NonNull;
import lombok.experimental.StandardException;

@StandardException
public final class ApiSixException extends RuntimeException {

    public ApiSixException(@NonNull URI uri, int statusCode, @NonNull String message) {
        this(String.format("Uri: %s, Status Code: %d, %s", uri, statusCode, message));
    }
}
