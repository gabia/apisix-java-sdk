package com.gabia.cloud.apisix.s3gateway.plugin;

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
public final class AwsSigv4SignPluginConfiguration implements PluginConfiguration {

    @NonNull private String upstreamId;

    @NonNull private String accessKey;

    @NonNull private String secretKey;

    @NonNull @Override
    public String getName() {
        return "aws-sigv4-sign";
    }
}
