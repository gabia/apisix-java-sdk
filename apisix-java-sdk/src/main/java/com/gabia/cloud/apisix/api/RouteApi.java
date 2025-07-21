package com.gabia.cloud.apisix.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.JacksonBodyPublisher;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Identifiable;
import com.gabia.cloud.apisix.model.Route;
import com.gabia.cloud.apisix.model.RouteRequest;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.net.http.HttpRequest;
import java.util.stream.StreamSupport;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class RouteApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ObjectMapper mapper;

    @NonNull private final ApiSixRequestExecutor executor;

    /**
     * <p>Finds all routes.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link Route} objects representing all routes in the system.
     */
    @NonNull public Iterable<Route> findAll() {

        return () -> StreamSupport.stream(
                        new ApisixResponseIterable(
                                        properties,
                                        executor,
                                        properties.getHost().resolve(BASE_PATH.resolve("routes")))
                                .spliterator(),
                        false)
                .map(node -> mapper.convertValue(node.get("value"), Route.class))
                .iterator();
    }

    /**
     * <p>Finds a route by its ID.</p>
     * @param entity the route identifier (ID) to find
     * @throws java.util.NoSuchElementException if the route is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Route} object representing the route with the specified ID.
     */
    @NonNull public Route findById(@NonNull Identifiable entity) {
        return findById(entity.getId());
    }

    /**
     * <p>Finds a route by its ID.</p>
     * @param id the ID of the route to find
     * @throws java.util.NoSuchElementException if the route is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Route} object representing the route with the specified ID.
     */
    @NonNull public Route findById(@NonNull String id) {

        var request =
                properties.newRequest(BASE_PATH.resolve("routes/" + id)).GET().build();

        var response = executor.process(request);

        var value = response.body().get("value");
        assert value != null;

        return mapper.convertValue(value, Route.class);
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
                    .newRequest(BASE_PATH.resolve("routes"))
                    .POST(new JacksonBodyPublisher(mapper, route))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        var response = executor.process(request);

        var body = response.body();
        assert body != null;
        assert body.get("value") != null;

        return mapper.convertValue(body.get("value"), Route.class);
    }

    /**
     * <p>Creates or updates a route.</p>
     * @param entity the route identifier (ID) to create or update
     * @param route the route request containing the details of the route to create or update
     * @throws java.util.NoSuchElementException if the route is not found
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
     * @throws java.util.NoSuchElementException if the route is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Route} object representing the created or updated route.
     */
    @NonNull public Route apply(@NonNull String id, @NonNull RouteRequest route) {

        HttpRequest request;
        try {
            request = properties
                    .newRequest(BASE_PATH.resolve("routes/" + id))
                    .PUT(new JacksonBodyPublisher(mapper, route))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        var response = executor.process(request);

        var body = response.body();
        assert body != null;
        assert body.get("value") != null;

        return mapper.convertValue(body.get("value"), Route.class);
    }

    /**
     * <p>Deletes a route by its ID.</p>
     * @param entity the route identifier (ID) to delete
     * @throws java.util.NoSuchElementException if the route is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull Identifiable entity) {

        var request = properties
                .newRequest(BASE_PATH.resolve("routes/" + entity.getId()))
                .DELETE()
                .build();

        executor.process(request);
    }
}
