package com.gabia.cloud.apisix.s3gateway.plugin;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.util.List;
import java.util.Map;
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
public final class GcloudSubnetRestrictionPluginConfiguration implements PluginConfiguration {

    @Nullable private Boolean blockNonMatching;

    @Nullable private String errorCode;

    @Singular
    @Nullable private Map<String, Rule> rules;

    @Override
    public @NonNull String getName() {
        return "gcloud-subnet-restriction";
    }

    @Getter
    @Builder
    @ToString
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    @AllArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class Rule {

        @Nullable @Singular
        @JsonProperty("whitelist")
        private List<String> whitelists;

        @Nullable @Singular
        @JsonProperty("blacklist")
        private List<String> blacklists;
    }
}
