/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.api;

import com.gabiacloud.apisix.component.ApiSixRequestExecutor;
import com.gabiacloud.apisix.component.ApisixResponseIterable;
import com.gabiacloud.apisix.component.RequestBodySerializer;
import com.gabiacloud.apisix.component.ResponseBodyConverter;
import com.gabiacloud.apisix.exception.ApiSixException;
import com.gabiacloud.apisix.model.GlobalRule;
import com.gabiacloud.apisix.model.GlobalRuleRequest;
import com.gabiacloud.apisix.model.Identifiable;
import com.gabiacloud.apisix.property.ApiSixProperty;
import com.gabiacloud.apisix.util.AdminPathUtil;
import java.io.IOException;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class GlobalRuleApi {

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
                properties, executor, converter, AdminPathUtil.collection("global_rules"), GlobalRule.class);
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
                .newRequest(AdminPathUtil.resource("global_rules", id))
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
                    .newRequest(AdminPathUtil.resource("global_rules", id))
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
                .newRequest(AdminPathUtil.resource("global_rules", entity.getId()))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
