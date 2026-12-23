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
import com.gabiacloud.apisix.model.Identifiable;
import com.gabiacloud.apisix.model.Route;
import com.gabiacloud.apisix.model.RouteRequest;
import com.gabiacloud.apisix.property.ApiSixProperty;
import com.gabiacloud.apisix.util.AdminPathUtil;
import java.io.IOException;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class RouteApi {

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final RequestBodySerializer serializer;

    @NonNull private final ResponseBodyConverter converter;

    /**
     * <p>Finds all routes.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link Route} objects representing all routes in the system.
     */
    @NonNull public Iterable<Route> findAll() {

        return new ApisixResponseIterable<>(
                properties, executor, converter, AdminPathUtil.collection("routes"), Route.class);
    }

    /**
     * <p>Finds a route by its ID.</p>
     * @param entity the route identifier (ID) to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Route} object representing the route with the specified ID, or null if not found.
     */
    @Nullable public Route findById(@NonNull Identifiable entity) {
        return findById(entity.getId());
    }

    /**
     * <p>Finds a route by its ID.</p>
     * @param id the ID of the route to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Route} object representing the route with the specified ID, or null if not found.
     */
    @Nullable public Route findById(@NonNull String id) {

        var request = properties
                .newRequest(AdminPathUtil.resource("routes", id))
                .GET()
                .build();

        try {
            var response = executor.process(request);
            if (response.statusCode() == 404) {
                response.body().close();
                return null;
            }

            try (var body = response.body()) {
                return converter.convertValue(body, Route.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Creates a new route.</p>
     * @param route the route request containing the details of the route to create
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Route} object representing the newly created route.
     */
    @NonNull public Route create(@NonNull RouteRequest route) {

        HttpRequest request;
        try {
            request = properties
                    .newRequest(AdminPathUtil.collection("routes"))
                    .POST(serializer.create(route))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            var response = executor.process(request);
            try (var body = response.body()) {
                return converter.convertValue(body, Route.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Creates or updates a route.</p>
     * @param entity the route identifier (ID) to create or update
     * @param route the route request containing the details of the route to create or update
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Route} object representing the created or updated route.
     */
    @NonNull public Route apply(@NonNull Identifiable entity, @NonNull RouteRequest route) {
        return apply(entity.getId(), route);
    }

    /**
     * <p>Creates or updates a route by its ID.</p>
     * @param id the ID of the route to create or update
     * @param route the route request containing the details of the route to create or update
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Route} object representing the created or updated route.
     */
    @NonNull public Route apply(@NonNull String id, @NonNull RouteRequest route) {

        HttpRequest request;
        try {
            request = properties
                    .newRequest(AdminPathUtil.resource("routes", id))
                    .PUT(serializer.create(route))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            var response = executor.process(request);
            try (var body = response.body()) {
                return converter.convertValue(body, Route.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Deletes a route by its ID.</p>
     * @param entity the route identifier (ID) to delete
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull Identifiable entity) {

        var request = properties
                .newRequest(AdminPathUtil.resource("routes", entity.getId()))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
