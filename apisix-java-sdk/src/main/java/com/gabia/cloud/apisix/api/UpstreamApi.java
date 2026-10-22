package com.gabia.cloud.apisix.api;

import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.RequestBodySerializer;
import com.gabia.cloud.apisix.component.ResponseBodyConverter;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Identifiable;
import com.gabia.cloud.apisix.model.Upstream;
import com.gabia.cloud.apisix.model.UpstreamRequest;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class UpstreamApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty property;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final RequestBodySerializer serializer;

    @NonNull private final ResponseBodyConverter converter;

    /**
     * <p>Finds all upstreams.</p>
     *
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link Upstream} objects representing all upstreams in the system.
     */
    @NonNull public Iterable<Upstream> findAll() {
        return new ApisixResponseIterable<>(
                property,
                executor,
                converter,
                property.getHost().resolve(BASE_PATH.resolve("upstreams")),
                Upstream.class);
    }

    /**
     * <p>Finds an upstream by its ID.</p>
     *
     * @param entity the upstream identifier (ID) to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Upstream} object representing the upstream with the specified ID, or null if not found.
     */
    @Nullable public Upstream findById(@NonNull Identifiable entity) {
        return findById(entity.getId());
    }

    /**
     * <p>Finds an upstream by its ID.</p>
     *
     * @param id the ID of the upstream to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Upstream} object representing the upstream with the specified ID, or null if not found.
     */
    @Nullable public Upstream findById(String id) {

        var request =
                property.newRequest(BASE_PATH.resolve("upstreams/" + id)).GET().build();

        try {
            var response = executor.process(request);
            if (response.statusCode() == 404) {
                response.body().close();
                return null;
            }
            try (var body = response.body()) {
                return converter.convertValue(body, Upstream.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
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
                    .POST(serializer.create(upstream))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            var response = executor.process(request);
            try (var body = response.body()) {
                return converter.convertValue(body, Upstream.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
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
                    .PUT(serializer.create(payload))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            var response = executor.process(httpRequest);
            try (var body = response.body()) {
                return converter.convertValue(body, Upstream.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Deletes a specific upstream by its ID.</p>
     *
     * @param entity the upstream identifier (ID) to delete
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull Identifiable entity) {
        var request = property.newRequest(BASE_PATH.resolve("upstreams/" + entity.getId()))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
