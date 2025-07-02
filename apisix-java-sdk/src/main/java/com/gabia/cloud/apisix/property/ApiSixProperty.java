package com.gabia.cloud.apisix.property;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.jspecify.annotations.NonNull;

@Getter
@Builder
@AllArgsConstructor
public final class ApiSixProperty {

    @NonNull private final String host;

    @NonNull private final String apikey;

    private final boolean sslEnabled;
}
