package com.gabia.cloud.apisix.model;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public interface Labelable {

    @Nullable Map<String, String> getLabels();
}
