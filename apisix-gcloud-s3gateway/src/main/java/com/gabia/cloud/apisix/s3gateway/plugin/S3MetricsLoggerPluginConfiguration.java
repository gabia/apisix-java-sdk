package com.gabia.cloud.apisix.s3gateway.plugin;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.gabia.cloud.apisix.plugin.PluginConfiguration;
import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Singular;
import lombok.ToString;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Configuration for the {@code s3-metrics-logger} APISIX plugin.
 *
 * <p>In addition to the properties declared directly by the plugin, APISIX {@code
 * batch_processor_manager:wrap_schema()} adds the common {@code name}, {@code max_retry_count},
 * {@code retry_delay}, {@code buffer_duration}, {@code inactive_timeout}, and {@code
 * batch_max_size} properties to the effective plugin schema. They map to {@link
 * #getProcessorName()}, {@link #getMaxRetryCount()}, {@link #getRetryDelay()}, {@link
 * #getBufferDuration()}, {@link #getInactiveTimeout()}, and {@link #getBatchMaxSize()}.
 *
 * @see <a
 *     href="https://github.com/apache/apisix/blob/3.13.0/apisix/utils/batch-processor-manager.lua">APISIX
 *     batch processor schema wrapper</a>
 * @see <a href="https://github.com/apache/apisix/blob/3.13.0/apisix/utils/batch-processor.lua">APISIX
 *     common batch processor schema</a>
 */
@Getter
@Builder
@ToString
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class S3MetricsLoggerPluginConfiguration implements PluginConfiguration {

    @NonNull private String networkType;

    @NonNull @Singular
    private List<@NonNull String> endpointAddrs;

    @Nullable private String indexPrefix;

    @Nullable private AuthConfiguration auth;

    @Nullable private Integer timeout;

    @Nullable private Boolean sslVerify;

    @Nullable private Boolean includeReqBody;

    /**
     * APISIX expression rules that determine whether to include the request body.
     *
     * <p>Each rule is heterogeneous: variable names and operators are strings, while operands may be
     * strings, numbers, booleans, lists, or nested expression arrays.
     *
     * <p>Jackson preserves each operand's runtime type when serializing it to JSON; it does not
     * convert operands to strings.
     *
     * <p>APISIX {@code log-util.lua} evaluates these rules against Nginx variables when it builds the
     * request log entry.
     *
     * <pre>{@code
     * List.of(
     *     List.of("arg_ttl", ">=", 3600),
     *     List.of("arg_version", "in", List.of("v1", "v2"))
     * )
     * }</pre>
     *
     * @see <a href="https://github.com/api7/lua-resty-expr#comparison-operators">APISIX expression
     *     operators</a>
     * @see <a href="https://github.com/apache/apisix/blob/master/apisix/utils/log-util.lua">APISIX
     *     log-util implementation</a>
     */
    @Nullable private List<@NonNull List<@NonNull Object>> includeReqBodyExpr;

    @Nullable private Boolean includeRespBody;

    /**
     * APISIX expression rules that determine whether to include the response body.
     *
     * <p>It uses the same heterogeneous expression format as {@link #getIncludeReqBodyExpr()}.
     * APISIX {@code log-util.lua} evaluates these rules against Nginx variables while it collects the
     * response body.
     *
     * @see #getIncludeReqBodyExpr()
     */
    @Nullable private List<@NonNull List<@NonNull Object>> includeRespBodyExpr;

    /**
     * Name used by the APISIX batch processor for log and metric identification.
     *
     * <p>This differs from {@link #getName()}, which identifies the plugin as {@code
     * s3-metrics-logger} in the Java SDK. {@link JsonProperty} maps this field to the APISIX {@code
     * name} property instead of the default {@code processor_name} produced by the snake-case naming
     * strategy.
     *
     * <p>If omitted, {@code batch_processor_manager:wrap_schema()} supplies {@code
     * s3-metrics-logger} as the default value.
     *
     * @see #getName()
     */
    @Nullable @JsonProperty("name")
    private String processorName;

    @Nullable private Integer maxRetryCount;

    @Nullable private Integer retryDelay;

    @Nullable private Integer bufferDuration;

    @Nullable private Integer inactiveTimeout;

    @Nullable private Integer batchMaxSize;

    @Override
    public @NonNull String getName() {
        return "s3-metrics-logger";
    }

    @Getter
    @Builder
    @ToString
    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    @AllArgsConstructor(access = AccessLevel.PRIVATE)
    public static final class AuthConfiguration {

        @NonNull private String username;

        @NonNull @ToString.Exclude
        private String password;
    }
}
