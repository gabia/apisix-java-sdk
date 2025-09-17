package com.gabia.cloud.apisix.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.JacksonBodyPublisher;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.GlobalRule;
import com.gabia.cloud.apisix.model.GlobalRuleRequest;
import com.gabia.cloud.apisix.model.Identifiable;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.net.http.HttpRequest;
import java.util.stream.StreamSupport;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class GlobalRuleApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ObjectMapper mapper;

    @NonNull private final ApiSixRequestExecutor executor;

    /**
     * <p>Finds all global rules.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link GlobalRule} objects representing all global rules in the system.
     */
    @NonNull public Iterable<GlobalRule> findAll() {
        return () -> StreamSupport.stream(
                        new ApisixResponseIterable(
                                        properties,
                                        executor,
                                        properties.getHost().resolve(BASE_PATH.resolve("global_rules")))
                                .spliterator(),
                        false)
                .map(node -> mapper.convertValue(node.get("value"), GlobalRule.class))
                .iterator();
    }

    /**
     * <p>Finds a global rule by its identifiable entity.</p>
     * @param entity the identifiable entity representing the global rule to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return the {@link GlobalRule} object representing the found global rule
     */
    @NonNull public GlobalRule findById(@NonNull Identifiable entity) {
        return findById(entity.getId());
    }

    /**
     * <p>Finds a global rule by its ID.</p>
     * @param id the ID of the global rule to find
     * @throws java.util.NoSuchElementException if no global rule with the specified ID is found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return the {@link GlobalRule} object representing the found global rule
     */
    @NonNull public GlobalRule findById(@NonNull String id) {
        var request = properties
                .newRequest(BASE_PATH.resolve("global_rules/" + id))
                .GET()
                .build();

        var response = executor.process(request);

        var value = response.body().get("value");
        assert value != null;

        return mapper.convertValue(value, GlobalRule.class);
    }

    /**
     * <p>Applies a new global rule with the specified ID and request data.</p>
     * @param id the ID of the global rule to apply
     * @param request the {@link GlobalRuleRequest} object containing the data for the new global rule
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return the {@link GlobalRule} object representing the newly applied global rule
     */
    @NonNull public GlobalRule apply(@NonNull String id, @NonNull GlobalRuleRequest request) {
        HttpRequest httpRequest;
        try {
            httpRequest = properties
                    .newRequest(BASE_PATH.resolve("global_rules/" + id))
                    .PUT(new JacksonBodyPublisher(mapper, request))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        var response = executor.process(httpRequest);

        var body = response.body();
        assert body != null;
        assert body.get("value") != null;

        return mapper.convertValue(body.get("value"), GlobalRule.class);
    }

    /**
     * <p>Deletes a global rule identified by the specified entity.</p>
     * @param entity the identifiable entity representing the global rule to delete
     * @throws java.util.NoSuchElementException if no global rule with the specified ID is found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull Identifiable entity) {
        var request = properties
                .newRequest(BASE_PATH.resolve("global_rules/" + entity.getId()))
                .DELETE()
                .build();

        executor.process(request);
    }
}
