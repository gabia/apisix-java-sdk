package com.gabia.cloud.apisix.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.JacksonBodyPublisher;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Identifiable;
import com.gabia.cloud.apisix.model.Upstream;
import com.gabia.cloud.apisix.model.UpstreamRequest;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.net.http.HttpRequest;
import java.util.stream.StreamSupport;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class UpstreamApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty property;

    @NonNull private final ObjectMapper mapper;

    @NonNull private final ApiSixRequestExecutor executor;

    /**
     * <p>Finds all upstreams.</p>
     *
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link Upstream} objects representing all upstreams in the system.
     */
    @NonNull public Iterable<Upstream> findAll() {
        return () -> StreamSupport.stream(
                        new ApisixResponseIterable(
                                        property, executor, property.getHost().resolve(BASE_PATH.resolve("upstreams")))
                                .spliterator(),
                        false)
                .map(node -> mapper.convertValue(node.get("value"), Upstream.class))
                .iterator();
    }

    /**
     * <p>Finds an upstream by its ID.</p>
     *
     * @param entity the upstream identifier (ID) to find
     * @throws java.util.NoSuchElementException if the upstream is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Upstream} object representing the upstream with the specified ID.
     */
    @NonNull public Upstream findById(@NonNull Identifiable entity) {
        return findById(entity.getId());
    }

    /**
     * <p>Finds an upstream by its ID.</p>
     *
     * @param id the ID of the upstream to find
     * @throws java.util.NoSuchElementException if the upstream is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Upstream} object representing the upstream with the specified ID.
     */
    @NonNull public Upstream findById(String id) {

        var request =
                property.newRequest(BASE_PATH.resolve("upstreams/" + id)).GET().build();

        var response = executor.process(request);

        var value = response.body().get("value");
        assert value != null;

        return mapper.convertValue(value, Upstream.class);
    }

    /**
     * <p>Creates a new upstream.</p>
     *
     * @param upstream the upstream request containing the details of the upstream to create
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Upstream} object representing the newly created upstream.
     */
    @NonNull public Upstream create(@NonNull UpstreamRequest upstream) {
        HttpRequest request;
        try {
            request = property.newRequest(BASE_PATH.resolve("upstreams"))
                    .POST(new JacksonBodyPublisher(mapper, upstream))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        var response = executor.process(request);

        var body = response.body();
        assert body != null;
        assert body.get("value") != null;

        return mapper.convertValue(body.get("value"), Upstream.class);
    }

    /**
     * <p>Creates or updates an upstream.</p>
     *
     * @param entity  the upstream identifier (ID) to create or update
     * @param payload the upstream request object containing the details of the upstream to create or update
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Upstream} object representing the created or updated upstream.
     */
    @NonNull public Upstream apply(@NonNull Identifiable entity, @NonNull UpstreamRequest payload) {
        return apply(entity.getId(), payload);
    }

    /**
     * <p>Creates or updates an upstream by its ID.</p>
     *
     * @param id      the ID of the upstream to create or update
     * @param payload the upstream request object containing the details of the upstream to create or update
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Upstream} object representing the created or updated upstream.
     */
    @NonNull public Upstream apply(@NonNull String id, @NonNull UpstreamRequest payload) {
        HttpRequest httpRequest;
        try {
            httpRequest = property.newRequest(BASE_PATH.resolve("upstreams/" + id))
                    .PUT(new JacksonBodyPublisher(mapper, payload))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        var response = executor.process(httpRequest);

        var body = response.body();
        assert body != null;
        assert body.get("value") != null;

        return mapper.convertValue(body.get("value"), Upstream.class);
    }

    /**
     * <p>Deletes a specific upstream by its ID.</p>
     *
     * @param entity the upstream identifier (ID) to delete
     * @throws java.util.NoSuchElementException if the upstream is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull Identifiable entity) {
        var request = property.newRequest(BASE_PATH.resolve("upstreams/" + entity.getId()))
                .DELETE()
                .build();

        executor.process(request);
    }
}
