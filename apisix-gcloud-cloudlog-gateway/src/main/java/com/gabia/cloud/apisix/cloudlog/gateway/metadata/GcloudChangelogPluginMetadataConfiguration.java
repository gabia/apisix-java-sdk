package com.gabia.cloud.apisix.cloudlog.gateway.metadata;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gabia.cloud.apisix.plugin.PluginMetadataConfiguration;
import java.time.Instant;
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
public final class GcloudChangelogPluginMetadataConfiguration implements PluginMetadataConfiguration {

    @NonNull private String version;

    @NonNull private String description;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @NonNull private Instant appliedAt;

    @Override
    public @NonNull String getName() {
        return "gcloud-changelog";
    }
}
