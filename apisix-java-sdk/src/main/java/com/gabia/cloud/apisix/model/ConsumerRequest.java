package com.gabia.cloud.apisix.model;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.util.Map;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Singular;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class ConsumerRequest {

    @NonNull private final String username;

    @Nullable private final String groupId;

    @Nullable @Singular
    private final Map<String, PluginConfiguration> plugins;

    @Nullable private final String desc;

    @Nullable private final Map<String, String> labels;
}
