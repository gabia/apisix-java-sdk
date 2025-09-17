package com.gabia.cloud.apisix.s3gateway.metadata;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gabia.cloud.apisix.plugin.PluginMetadataConfiguration;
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
@JsonIgnoreProperties(ignoreUnknown = true)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class AwsSigv4SignPluginMetadataConfiguration implements PluginMetadataConfiguration {

    @NonNull private String region;

    @NonNull private String anonymousConsumer;

    @Override
    public @NonNull String getName() {
        return "aws-sigv4-sign";
    }
}
