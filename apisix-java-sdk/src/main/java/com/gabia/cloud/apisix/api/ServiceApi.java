package com.gabia.cloud.apisix.api;

import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.RequestBodySerializer;
import com.gabia.cloud.apisix.component.ResponseBodyConverter;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Identifiable;
import com.gabia.cloud.apisix.model.Service;
import com.gabia.cloud.apisix.model.ServiceRequest;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class ServiceApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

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
                properties,
                executor,
                converter,
                properties.getHost().resolve(BASE_PATH.resolve("services")),
                Service.class);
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
        var request =
                properties.newRequest(BASE_PATH.resolve("services/" + id)).GET().build();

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
                    .newRequest(BASE_PATH.resolve("services"))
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
                    .newRequest(BASE_PATH.resolve("services/" + id))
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
                .newRequest(BASE_PATH.resolve("services/" + entity.getId()))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
