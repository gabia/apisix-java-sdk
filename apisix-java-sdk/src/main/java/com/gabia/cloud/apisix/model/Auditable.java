package com.gabia.cloud.apisix.model;

import java.time.Instant;
import org.jspecify.annotations.NonNull;

public interface Auditable {

    @NonNull Instant getCreateTime();

    @NonNull Instant getUpdateTime();
}
