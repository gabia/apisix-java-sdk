package com.gabia.cloud.apisix.model;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.Instant;
import java.util.Map;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@ToString
@NoArgsConstructor(force = true, access = AccessLevel.PRIVATE)
@EqualsAndHashCode(onlyExplicitlyIncluded = true, cacheStrategy = EqualsAndHashCode.CacheStrategy.LAZY)
public final class ConsumerResponse {

    @NonNull @EqualsAndHashCode.Include
    private final String username;

    @Nullable private final String groupId;

    @Nullable private final Map<String, JsonNode> plugins;

    @Nullable private final Map<String, String> labels;

    @Nullable private final String desc;

    @Nullable private final Instant createTime;

    @Nullable private final Instant updateTime;
}
