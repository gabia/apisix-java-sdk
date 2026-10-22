package com.gabia.cloud.apisix.component;

import java.io.IOException;
import java.io.InputStream;
import org.jspecify.annotations.NonNull;

public interface ErrorMessageResolver {

    @NonNull String resolve(@NonNull InputStream body) throws IOException;
}
