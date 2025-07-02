package com.gabia.cloud.apisix.plugin;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.jspecify.annotations.NonNull;

public interface PluginConfiguration {

    @NonNull @JsonIgnore
    String getName();
}
