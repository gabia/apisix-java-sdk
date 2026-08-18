package com.gabia.cloud.apisix.cloudlog.gateway.plugin;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@Getter
@Builder
@ToString
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class ConsumerDispatchPluginConfiguration implements PluginConfiguration {

    @NonNull private String upstreamId;

    @Override
    public @NonNull String getName() {
        return "consumer-dispatch";
    }
}
