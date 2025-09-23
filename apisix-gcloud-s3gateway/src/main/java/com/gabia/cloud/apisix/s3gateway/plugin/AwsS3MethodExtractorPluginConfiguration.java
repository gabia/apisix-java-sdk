package com.gabia.cloud.apisix.s3gateway.plugin;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@ToString
@JsonInclude(JsonInclude.Include.NON_NULL) // 필드가 없는 객체도 '{}'로 직렬화하기 위함
public final class AwsS3MethodExtractorPluginConfiguration implements PluginConfiguration {

    @Override
    public @NonNull String getName() {
        return "aws-s3-method-extractor";
    }
}
