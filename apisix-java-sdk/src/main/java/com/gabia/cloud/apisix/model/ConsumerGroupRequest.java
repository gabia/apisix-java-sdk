package com.gabia.cloud.apisix.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@Getter
@Builder
@ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class ConsumerGroupRequest {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @NonNull private Map<String, PluginConfiguration> plugins;

    public static ConsumerGroupRequest.@NonNull ConsumerGroupRequestBuilder from(@NonNull ConsumerGroup group) {
        return ConsumerGroupRequest.builder().plugins(group.getPlugins());
    }

    public static final class ConsumerGroupRequestBuilder {

        private final Map<String, PluginConfiguration> plugins = new HashMap<>();

        @NonNull public ConsumerGroupRequestBuilder plugins(@NonNull Collection<? extends PluginConfiguration> configurations) {
            for (PluginConfiguration configuration : configurations) {
                plugins.put(configuration.getName(), configuration);
            }
            return this;
        }

        @NonNull public ConsumerGroupRequestBuilder plugin(@NonNull PluginConfiguration configuration) {
            plugins.put(configuration.getName(), configuration);
            return this;
        }

        @NonNull public ConsumerGroupRequestBuilder clearPlugins() {
            plugins.clear();
            return this;
        }
    }
}
