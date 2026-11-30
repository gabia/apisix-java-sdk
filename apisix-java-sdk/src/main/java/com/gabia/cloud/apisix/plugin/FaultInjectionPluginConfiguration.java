package com.gabia.cloud.apisix.plugin;

import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@Getter
@Builder
@ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
public final class FaultInjectionPluginConfiguration implements PluginConfiguration {

    @NonNull private final AbortConfiguration abort;

    @Override
    public @NonNull String getName() {
        return "fault-injection";
    }

    @Getter
    @Builder
    @ToString
    @AllArgsConstructor(access = AccessLevel.PRIVATE)
    @NoArgsConstructor(access = AccessLevel.PRIVATE, force = true)
    public static final class AbortConfiguration {

        private final int httpStatus;

        /** abort 적용 조건, 바깥 목록은 OR이고 안쪽 목록은 AND로 묶은 lua-resty-expr 식 */
        @Nullable private final List<List<List<String>>> vars;
    }
}
