package com.gabia.cloud.apisix.s3gateway.plugin;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.util.Set;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Singular;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@ToString
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class AwsSigv4AuthPluginConfiguration implements PluginConfiguration {

    @Nullable private String alias;

    @Nullable private String accessKey;

    @Nullable private String secretKey;

    @Nullable @Singular
    private Set<String> roles;

    @Override
    public @NonNull String getName() {
        return "aws-sigv4-auth";
    }
}
