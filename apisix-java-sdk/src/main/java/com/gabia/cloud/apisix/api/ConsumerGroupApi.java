package com.gabia.cloud.apisix.api;

import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.RequestBodySerializer;
import com.gabia.cloud.apisix.component.ResponseBodyConverter;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.ConsumerGroup;
import com.gabia.cloud.apisix.model.ConsumerGroupRequest;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class ConsumerGroupApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty property;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final RequestBodySerializer serializer;

    @NonNull private final ResponseBodyConverter converter;

    /**
     * <p>Finds all consumer groups.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link ConsumerGroup} objects representing all consumer groups in the system.
     */
    @NonNull public Iterable<ConsumerGroup> findAll() {
        return new ApisixResponseIterable<>(
                property,
                executor,
                converter,
                property.getHost().resolve(BASE_PATH.resolve("consumer_groups")),
                ConsumerGroup.class);
    }

    /**
     * <p>Finds a consumer group by its ID.</p>
     * @param id the ID of the consumer group to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link ConsumerGroup} object representing the consumer group with the specified ID, or null if not found.
     */
    @Nullable public ConsumerGroup findById(@NonNull String id) {
        var request = property.newRequest(BASE_PATH.resolve("consumer_groups/" + id))
                .GET()
                .build();

        try {
            var response = executor.process(request);
            if (response.statusCode() == 404) {
                response.body().close();
                return null;
            }
            try (var body = response.body()) {
                return converter.convertValue(body, ConsumerGroup.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Creates or updates a consumer group.</p>
     * @param id the ID of the consumer group to create or update
     * @param payload the request payload containing the details of the consumer group
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link ConsumerGroup} object representing the created or updated consumer group.
     */
    @NonNull public ConsumerGroup apply(@NonNull String id, @NonNull ConsumerGroupRequest payload) {
        HttpRequest request;

        try {
            request = property.newRequest(BASE_PATH.resolve("consumer_groups/" + id))
                    .PUT(serializer.create(payload))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        var result = findById(id);
        assert result != null;

        return result;
    }

    /**
     * <p>Deletes a consumer group by its ID.</p>
     * @param entity the consumer group to delete
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull ConsumerGroup entity) {
        var request = property.newRequest(BASE_PATH.resolve("consumer_groups/" + entity.getId()))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
