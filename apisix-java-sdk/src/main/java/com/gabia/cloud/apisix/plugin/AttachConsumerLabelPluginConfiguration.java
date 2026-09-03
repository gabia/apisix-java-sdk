package com.gabia.cloud.apisix.plugin;

import java.util.Map;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Singular;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@Getter
@Builder
@ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
public final class AttachConsumerLabelPluginConfiguration implements PluginConfiguration {

    @NonNull @Singular
    private final Map<String, String> headers;

    @Override
    public @NonNull String getName() {
        return "attach-consumer-label";
    }
}
