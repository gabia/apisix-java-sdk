package com.gabia.cloud.apisix.api;

import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.RequestBodySerializer;
import com.gabia.cloud.apisix.component.ResponseBodyConverter;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.GlobalRule;
import com.gabia.cloud.apisix.model.GlobalRuleRequest;
import com.gabia.cloud.apisix.model.Identifiable;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class GlobalRuleApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final RequestBodySerializer serializer;

    @NonNull private final ResponseBodyConverter converter;

    /**
     * <p>Finds all global rules.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link GlobalRule} objects representing all global rules in the system.
     */
    @NonNull public Iterable<GlobalRule> findAll() {
        return new ApisixResponseIterable<>(
                properties,
                executor,
                converter,
                properties.getHost().resolve(BASE_PATH.resolve("global_rules")),
                GlobalRule.class);
    }

    /**
     * <p>Finds a global rule by its identifiable entity.</p>
     * @param entity the identifiable entity representing the global rule to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return the {@link GlobalRule} object representing the found global rule, or null if not found.
     */
    @Nullable public GlobalRule findById(@NonNull Identifiable entity) {
        return findById(entity.getId());
    }

    /**
     * <p>Finds a global rule by its ID.</p>
     * @param id the ID of the global rule to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return the {@link GlobalRule} object representing the found global rule, or null if not found.
     */
    @Nullable public GlobalRule findById(@NonNull String id) {
        var request = properties
                .newRequest(BASE_PATH.resolve("global_rules/" + id))
                .GET()
                .build();

        try {
            var response = executor.process(request);
            if (response.statusCode() == 404) {
                response.body().close();
                return null;
            }
            try (var body = response.body()) {
                return converter.convertValue(body, GlobalRule.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Applies a new global rule with the specified ID and request data.</p>
     * @param id the ID of the global rule to apply
     * @param request the {@link GlobalRuleRequest} object containing the data for the new global rule
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return the {@link GlobalRule} object representing the newly applied global rule
     */
    @NonNull public GlobalRule apply(@NonNull String id, @NonNull GlobalRuleRequest request) {
        HttpRequest httpRequest;
        try {
            httpRequest = properties
                    .newRequest(BASE_PATH.resolve("global_rules/" + id))
                    .PUT(serializer.create(request))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            var response = executor.process(httpRequest);
            try (var body = response.body()) {
                return converter.convertValue(body, GlobalRule.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Deletes a global rule identified by the specified entity.</p>
     * @param entity the identifiable entity representing the global rule to delete
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull Identifiable entity) {
        var request = properties
                .newRequest(BASE_PATH.resolve("global_rules/" + entity.getId()))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
