package com.gabia.cloud.apisix.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.JacksonBodyPublisher;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Consumer;
import com.gabia.cloud.apisix.model.ConsumerRequest;
import com.gabia.cloud.apisix.model.UserNamed;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.net.http.HttpRequest;
import java.util.stream.StreamSupport;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class ConsumerApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ObjectMapper mapper;

    @NonNull private final ApiSixRequestExecutor executor;

    /**
     * <p>Finds all consumers.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link Consumer} objects representing all consumers in the system.
     */
    @NonNull public Iterable<Consumer> findAll() {
        return () -> StreamSupport.stream(
                        new ApisixResponseIterable(
                                        properties,
                                        executor,
                                        properties.getHost().resolve(BASE_PATH.resolve("consumers")))
                                .spliterator(),
                        false)
                .map(node -> mapper.convertValue(node.get("value"), Consumer.class))
                .iterator();
    }

    /**
     * <p>Finds a consumer by its username.</p>
     * @param entity the consumer identifier (username) to find
     * @throws java.util.NoSuchElementException if the consumer is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Consumer} object representing the consumer with the specified username.
     */
    @NonNull public Consumer findById(@NonNull UserNamed entity) {
        return findById(entity.getUsername());
    }

    /**
     * <p>Finds a consumer by its username.</p>
     * @param username the username of the consumer to find
     * @throws java.util.NoSuchElementException if the consumer is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link Consumer} object representing the consumer with the specified username.
     */
    @NonNull public Consumer findById(@NonNull String username) {
        var request = properties
                .newRequest(BASE_PATH.resolve("consumers/" + username))
                .GET()
                .build();

        var response = executor.process(request);

        var value = response.body().get("value");
        assert value != null;

        return mapper.convertValue(value, Consumer.class);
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
                    .PUT(new JacksonBodyPublisher(mapper, consumer))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        var response = executor.process(request);

        var body = response.body();
        assert body != null;
        assert body.get("value") != null;

        return mapper.convertValue(body.get("value"), Consumer.class);
    }

    /**
     * <p>Deletes a consumer by its username.</p>
     * @param entity the consumer identifier (username) to delete
     * @throws java.util.NoSuchElementException if the consumer is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull UserNamed entity) {
        var request = properties
                .newRequest(BASE_PATH.resolve("consumers/" + entity.getUsername()))
                .DELETE()
                .build();

        executor.process(request);
    }
}
