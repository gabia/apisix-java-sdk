package com.gabia.cloud.apisix.component;

import java.io.IOException;
import java.net.http.HttpRequest;
import org.jspecify.annotations.NonNull;

public interface RequestBodySerializer {

    HttpRequest.@NonNull BodyPublisher create(@NonNull Object payload) throws IOException;
}
