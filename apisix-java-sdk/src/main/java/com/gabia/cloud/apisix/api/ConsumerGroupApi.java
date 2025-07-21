package com.gabia.cloud.apisix.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.JacksonBodyPublisher;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.ConsumerGroup;
import com.gabia.cloud.apisix.model.ConsumerGroupRequest;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.net.http.HttpRequest;
import java.util.stream.StreamSupport;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class ConsumerGroupApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty property;

    @NonNull private final ObjectMapper mapper;

    @NonNull private final ApiSixRequestExecutor executor;

    /**
     * <p>Finds all consumer groups.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link ConsumerGroup} objects representing all consumer groups in the system.
     */
    @NonNull public Iterable<ConsumerGroup> findAll() {
        return () -> StreamSupport.stream(
                        new ApisixResponseIterable(
                                        property,
                                        executor,
                                        property.getHost().resolve(BASE_PATH.resolve("consumer_groups")))
                                .spliterator(),
                        false)
                .map(node -> mapper.convertValue(node.get("value"), ConsumerGroup.class))
                .iterator();
    }

    /**
     * <p>Finds a consumer group by its ID.</p>
     * @param id the ID of the consumer group to find
     * @throws java.util.NoSuchElementException if the consumer group is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link ConsumerGroup} object representing the consumer group with the specified ID.
     */
    @NonNull public ConsumerGroup findById(@NonNull String id) {
        var request = property.newRequest(BASE_PATH.resolve("consumer_groups/" + id))
                .GET()
                .build();

        var response = executor.process(request);

        return mapper.convertValue(response.body().get("value"), ConsumerGroup.class);
    }

    /**
     * <p>Creates or updates a consumer group.</p>
     * @param id the ID of the consumer group to create or update
     * @param payload the request payload containing the details of the consumer group
     * @throws java.util.NoSuchElementException if the consumer group is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link ConsumerGroup} object representing the created or updated consumer group.
     */
    @NonNull public ConsumerGroup apply(@NonNull String id, @NonNull ConsumerGroupRequest payload) {
        HttpRequest request;

        try {
            request = property.newRequest(BASE_PATH.resolve("consumer_groups/" + id))
                    .PUT(new JacksonBodyPublisher(mapper, payload))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        executor.process(request);

        return findById(id);
    }

    /**
     * <p>Deletes a consumer group by its ID.</p>
     * @param entity the consumer group to delete
     * @throws java.util.NoSuchElementException if the consumer group is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull ConsumerGroup entity) {
        var request = property.newRequest(BASE_PATH.resolve("consumer_groups/" + entity.getId()))
                .DELETE()
                .build();

        executor.process(request);
    }
}
