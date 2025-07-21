package com.gabia.cloud.apisix.s3gateway.plugin;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@ToString
public final class AwsS3MethodExtractorPluginConfiguration implements PluginConfiguration {

    @Override
    public @NonNull String getName() {
        return "aws-s3-method-extractor";
    }
}
