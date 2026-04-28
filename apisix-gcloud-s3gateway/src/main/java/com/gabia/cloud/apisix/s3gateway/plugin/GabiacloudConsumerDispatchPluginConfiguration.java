package com.gabia.cloud.apisix.s3gateway.plugin;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
public final class GabiacloudConsumerDispatchPluginConfiguration implements PluginConfiguration {

    @Nullable private final String upstreamId;

    @Override
    public @NonNull String getName() {
        return "gabiacloud_consumer_dispatch";
    }
}
