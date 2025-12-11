package com.gabia.cloud.apisix.model;

import java.util.Map;
import org.jspecify.annotations.NonNull;

public interface Labelable {

    @NonNull Map<String, String> getLabels();
}
