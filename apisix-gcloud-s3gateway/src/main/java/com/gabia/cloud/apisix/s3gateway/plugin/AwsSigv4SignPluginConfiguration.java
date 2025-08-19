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
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class AwsSigv4SignPluginConfiguration implements PluginConfiguration {

    @Nullable
    private String upstreamId;

    @Nullable private String accessKey;

    @Nullable private String secretKey;

    @NonNull @Override
    public String getName() {
        return "aws-sigv4-sign";
    }
}
