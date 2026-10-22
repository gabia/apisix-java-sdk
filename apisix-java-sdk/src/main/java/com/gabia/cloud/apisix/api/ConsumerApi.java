package com.gabia.cloud.apisix.api;

import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.RequestBodySerializer;
import com.gabia.cloud.apisix.component.ResponseBodyConverter;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Consumer;
import com.gabia.cloud.apisix.model.ConsumerRequest;
import com.gabia.cloud.apisix.model.UserNamed;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class ConsumerApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final RequestBodySerializer serializer;

    @NonNull private final ResponseBodyConverter converter;

    /**
     * <p>Finds all consumers.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link Consumer} objects representing all consumers in the system.
     */
    @NonNull public Iterable<Consumer> findAll() {
        return new ApisixResponseIterable<>(
                properties,
                executor,
                converter,
                properties.getHost().resolve(BASE_PATH.resolve("consumers")),
                Consumer.class);
    }

    /**
     * <p>Finds a consumer by its username.</p>
     * @param entity the consumer identifier (username) to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Consumer} object representing the consumer with the specified username.
     */
    @Nullable public Consumer findById(@NonNull UserNamed entity) {
        return findById(entity.getUsername());
    }

    /**
     * <p>Finds a consumer by its username.</p>
     * @param username the username of the consumer to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Consumer} object representing the consumer with the specified username.
     */
    @Nullable public Consumer findById(@NonNull String username) {
        var request = properties
                .newRequest(BASE_PATH.resolve("consumers/" + username))
                .GET()
                .build();

        try {
            var response = executor.process(request);
            if (response.statusCode() == 404) {
                response.body().close();
                return null;
            }

            try (var body = response.body()) {
                return converter.convertValue(body, Consumer.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Creates or updates a consumer.</p>
     * @param consumer the consumer request object containing the details of the consumer to create or update
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Consumer} object representing the created or updated consumer.
     */
    @NonNull public Consumer apply(@NonNull ConsumerRequest consumer) {

        HttpRequest request;
        try {
            request = properties
                    .newRequest(BASE_PATH.resolve("consumers"))
                    .PUT(serializer.create(consumer))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            var response = executor.process(request);

            try (var body = response.body()) {
                return converter.convertValue(body, Consumer.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Deletes a consumer by its username.</p>
     * @param entity the consumer identifier (username) to delete
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull UserNamed entity) {
        var request = properties
                .newRequest(BASE_PATH.resolve("consumers/" + entity.getUsername()))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
