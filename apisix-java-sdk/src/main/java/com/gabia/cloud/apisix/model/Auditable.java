package com.gabia.cloud.apisix.model;

import java.time.ZonedDateTime;
import org.jspecify.annotations.NonNull;

public interface Auditable {

    @NonNull ZonedDateTime getCreateTime();

    @NonNull ZonedDateTime getUpdateTime();
}
