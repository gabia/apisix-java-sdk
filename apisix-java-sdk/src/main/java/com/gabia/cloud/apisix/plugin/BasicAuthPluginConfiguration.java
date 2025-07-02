package com.gabia.cloud.apisix.plugin;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public final class BasicAuthPluginConfiguration implements PluginConfiguration {

    @Nullable private final String username;

    @Nullable private final String password;

    @Nullable private final Boolean hideCredentials;

    @Override
    public @NonNull String getName() {
        return "basic-auth";
    }
}
