package com.gabia.cloud.apisix.s3gateway.plugin;

import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import lombok.ToString;
import org.jspecify.annotations.NonNull;

@ToString
public final class CcUriRewritePluginConfiguration implements PluginConfiguration {

    @Override
    public @NonNull String getName() {
        return "cc-uri-rewrite";
    }
}
