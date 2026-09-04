package com.gabia.cloud.apisix.s3gateway.plugin;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class S3ProxyAuthRewritePluginConfiguration implements PluginConfiguration {

    @Override
    public @NonNull String getName() {
        return "s3-proxy-auth-rewrite";
    }
}
