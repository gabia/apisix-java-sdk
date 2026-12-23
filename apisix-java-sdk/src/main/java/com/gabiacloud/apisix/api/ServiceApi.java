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
import com.gabiacloud.apisix.model.Service;
import com.gabiacloud.apisix.model.ServiceRequest;
import com.gabiacloud.apisix.property.ApiSixProperty;
import com.gabiacloud.apisix.util.AdminPathUtil;
import java.io.IOException;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class ServiceApi {

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final RequestBodySerializer serializer;

    @NonNull private final ResponseBodyConverter converter;

    /**
     * <p>Finds all services.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link Service} objects representing all services in the system.
     */
    @NonNull public Iterable<Service> findAll() {
        return new ApisixResponseIterable<>(
                properties, executor, converter, AdminPathUtil.collection("services"), Service.class);
    }

    /**
     * <p>Finds a service by its ID.</p>
     * @param entity the service identifier (ID) to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Service} object representing the service with the specified ID, or null if not found.
     */
    @Nullable public Service findById(@NonNull Identifiable entity) {
        return findById(entity.getId());
    }

    /**
     * <p>Finds a service by its ID.</p>
     * @param id the ID of the service to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Service} object representing the service with the specified ID, or null if not found.
     */
    @Nullable public Service findById(@NonNull String id) {
        var request = properties
                .newRequest(AdminPathUtil.resource("services", id))
                .GET()
                .build();

        try {
            var response = executor.process(request);
            if (response.statusCode() == 404) {
                response.body().close();
                return null;
            }
            try (var body = response.body()) {
                return converter.convertValue(body, Service.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Creates a new service or updates an existing one.</p>
     * @param service the service request containing the details of the service to create or update
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Service} object representing the created or updated service.
     */
    @NonNull public Service create(@NonNull ServiceRequest service) {

        HttpRequest request;
        try {
            request = properties
                    .newRequest(AdminPathUtil.collection("services"))
                    .POST(serializer.create(service))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            var response = executor.process(request);
            try (var body = response.body()) {
                return converter.convertValue(body, Service.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Creates or updates a service.</p>
     * @param entity the service identifier (ID) to create or update
     * @param request the service request containing the details of the service to create or update
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Service} object representing the created or updated service.
     */
    @NonNull public Service apply(@NonNull Identifiable entity, @NonNull ServiceRequest request) {
        return apply(entity.getId(), request);
    }

    /**
     * <p>Creates or updates a service.</p>
     * @param id the service identifier (ID) to create or update
     * @param request the service request containing the details of the service to create or update
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Service} object representing the created or updated service.
     */
    @NonNull public Service apply(@NonNull String id, @NonNull ServiceRequest request) {
        HttpRequest httpRequest;
        try {
            httpRequest = properties
                    .newRequest(AdminPathUtil.resource("services", id))
                    .PUT(serializer.create(request))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            var response = executor.process(httpRequest);
            try (var body = response.body()) {
                return converter.convertValue(body, Service.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Deletes a service by its ID.</p>
     * @param entity the service identifier (ID) to delete
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull Identifiable entity) {
        var request = properties
                .newRequest(AdminPathUtil.resource("services", entity.getId()))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
