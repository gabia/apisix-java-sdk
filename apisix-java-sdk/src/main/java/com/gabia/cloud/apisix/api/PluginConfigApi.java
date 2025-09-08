package com.gabia.cloud.apisix.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.JacksonBodyPublisher;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Identifiable;
import com.gabia.cloud.apisix.model.PluginConfig;
import com.gabia.cloud.apisix.model.PluginConfigRequest;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.net.http.HttpRequest;
import java.util.stream.StreamSupport;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class PluginConfigApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ObjectMapper mapper;

    @NonNull private final ApiSixRequestExecutor executor;

    /**
     * <p>Finds all plugin configurations.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link PluginConfig} objects representing all plugin configurations in the system.
     */
    @NonNull public Iterable<PluginConfig> findAll() {
        return () -> StreamSupport.stream(
                        new ApisixResponseIterable(
                                        properties,
                                        executor,
                                        properties.getHost().resolve(BASE_PATH.resolve("plugin_configs")))
                                .spliterator(),
                        false)
                .map(node -> mapper.convertValue(node.get("value"), PluginConfig.class))
                .iterator();
    }

    /**
     * <p>Finds a plugin configuration by its ID.</p>
     * @param entity the plugin configuration identifier (ID) to find
     * @throws java.util.NoSuchElementException if the plugin configuration is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link PluginConfig} object representing the plugin configuration with the specified ID.
     */
    @NonNull public PluginConfig findById(@NonNull Identifiable entity) {
        return findById(entity.getId());
    }

    /**
     * <p>Finds a plugin configuration by its ID.</p>
     * @param id the plugin configuration identifier (ID) to find
     * @throws java.util.NoSuchElementException if the plugin configuration is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link PluginConfig} object representing the plugin configuration with the specified ID.
     */
    @NonNull public PluginConfig findById(@NonNull String id) {

        var request = properties
                .newRequest(BASE_PATH.resolve("plugin_configs/" + id))
                .GET()
                .build();

        var response = executor.process(request);

        var value = response.body().get("value");
        assert value != null;

        return mapper.convertValue(value, PluginConfig.class);
    }

    @NonNull public PluginConfig apply(@NonNull Identifiable entity, @NonNull PluginConfigRequest request) {
        return apply(entity.getId(), request);
    }

    /**
     * <p>Applies (creates or updates) a plugin configuration with the specified ID and configuration details.</p>
     * @param id the identifier (ID) of the plugin configuration to apply
     * @param config the {@link PluginConfigRequest} object containing the configuration details
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link PluginConfig} object representing the applied plugin configuration.
     */
    @NonNull public PluginConfig apply(@NonNull String id, @NonNull PluginConfigRequest config) {

        HttpRequest request;
        try {
            request = properties
                    .newRequest(BASE_PATH.resolve("plugin_configs/" + id))
                    .PUT(new JacksonBodyPublisher(mapper, config))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        var response = executor.process(request);

        var body = response.body();
        assert body != null;
        assert body.get("value") != null;

        return mapper.convertValue(body.get("value"), PluginConfig.class);
    }

    /**
     * <p>Deletes a plugin configuration by its ID.</p>
     * @param entity the plugin configuration identifier (ID) to delete
     * @throws java.util.NoSuchElementException if the plugin configuration is not found
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull Identifiable entity) {

        var request = properties
                .newRequest(BASE_PATH.resolve("plugin_configs/" + entity.getId()))
                .DELETE()
                .build();

        executor.process(request);
    }
}
