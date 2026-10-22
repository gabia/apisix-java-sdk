package com.gabia.cloud.apisix.s3gateway.plugin;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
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

    @Nullable private Long expiresAt;

    // apisix(lua cjson)는 빈 배열을 '{}'로 내려준다.
    @JsonSetter("roles")
    private void setRoles(@Nullable Object raw) {
        if (raw == null) {
            roles = null;
        } else if (raw instanceof Map<?, ?> map && map.isEmpty()) {
            roles = Set.of();
        } else if (raw instanceof Collection<?> collection) {
            var result = new HashSet<String>();
            for (var role : collection) result.add((String) role);
            roles = result;
        } else {
            throw new IllegalArgumentException("Unexpected roles value: " + raw);
        }
    }

    @Override
    public @NonNull String getName() {
        return "aws-sigv4-auth";
    }
}
