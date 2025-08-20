package com.gabia.cloud.apisix.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.JacksonBodyPublisher;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Identifiable;
import com.gabia.cloud.apisix.model.Service;
import com.gabia.cloud.apisix.model.ServiceRequest;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.net.http.HttpRequest;
import java.util.stream.StreamSupport;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class ServiceApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ObjectMapper mapper;

    @NonNull private final ApiSixRequestExecutor executor;

    /**
     * <p>Finds all services.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link Service} objects representing all services in the system.
     */
    @NonNull public Iterable<Service> findAll() {
        return () -> StreamSupport.stream(
                        new ApisixResponseIterable(
                                        properties,
                                        executor,
                                        properties.getHost().resolve(BASE_PATH.resolve("services")))
                                .spliterator(),
                        false)
                .map(node -> mapper.convertValue(node.get("value"), Service.class))
                .iterator();
    }

    /**
     * <p>Finds a service by its ID.</p>
     * @param entity the service identifier (ID) to find
     * @throws java.util.NoSuchElementException if the service is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Service} object representing the service with the specified ID.
     */
    @NonNull public Service findById(@NonNull Identifiable entity) {
        return findById(entity.getId());
    }

    /**
     * <p>Finds a service by its ID.</p>
     * @param id the ID of the service to find
     * @throws java.util.NoSuchElementException if the service is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Service} object representing the service with the specified ID.
     */
    @NonNull public Service findById(@NonNull String id) {
        var request =
                properties.newRequest(BASE_PATH.resolve("services/" + id)).GET().build();

        var response = executor.process(request);

        var value = response.body().get("value");
        assert value != null;

        return mapper.convertValue(value, Service.class);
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
                    .POST(new JacksonBodyPublisher(mapper, service))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        var response = executor.process(request);

        var body = response.body();
        assert body != null;
        assert body.get("value") != null;

        return mapper.convertValue(body.get("value"), Service.class);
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
                    .PUT(new JacksonBodyPublisher(mapper, request))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        var response = executor.process(httpRequest);

        var body = response.body();
        assert body != null;
        assert body.get("value") != null;

        return mapper.convertValue(body.get("value"), Service.class);
    }

    /**
     * <p>Deletes a service by its ID.</p>
     * @param entity the service identifier (ID) to delete
     * @throws java.util.NoSuchElementException if the service is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull Identifiable entity) {
        var request = properties
                .newRequest(BASE_PATH.resolve("services/" + entity.getId()))
                .DELETE()
                .build();

        executor.process(request);
    }
}
