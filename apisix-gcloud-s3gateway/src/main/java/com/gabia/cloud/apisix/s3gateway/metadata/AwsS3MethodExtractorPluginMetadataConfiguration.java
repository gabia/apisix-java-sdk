package com.gabia.cloud.apisix.s3gateway.metadata;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.gabia.cloud.apisix.plugin.PluginMetadataConfiguration;
import java.util.List;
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
@JsonIgnoreProperties(ignoreUnknown = true)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class AwsS3MethodExtractorPluginMetadataConfiguration implements PluginMetadataConfiguration {

    @NonNull @Singular
    @JsonProperty("domain")
    private List<String> domains;

    @Override
    public @NonNull String getName() {
        return "aws-s3-method-extractor";
    }
}
