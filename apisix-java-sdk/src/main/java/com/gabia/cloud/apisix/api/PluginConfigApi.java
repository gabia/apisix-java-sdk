package com.gabia.cloud.apisix.api;

import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.ApisixResponseIterable;
import com.gabia.cloud.apisix.component.RequestBodySerializer;
import com.gabia.cloud.apisix.component.ResponseBodyConverter;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Identifiable;
import com.gabia.cloud.apisix.model.PluginConfig;
import com.gabia.cloud.apisix.model.PluginConfigRequest;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class PluginConfigApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final RequestBodySerializer serializer;

    @NonNull private final ResponseBodyConverter converter;

    /**
     * <p>Finds all plugin configurations.</p>
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return an iterable of {@link PluginConfig} objects representing all plugin configurations in the system.
     */
    @NonNull public Iterable<PluginConfig> findAll() {
        return new ApisixResponseIterable<>(
                properties,
                executor,
                converter,
                properties.getHost().resolve(BASE_PATH.resolve("plugin_configs")),
                PluginConfig.class);
    }

    /**
     * <p>Finds a plugin configuration by its ID.</p>
     * @param entity the plugin configuration identifier (ID) to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link PluginConfig} object representing the plugin configuration with the specified ID, or null if not found.
     */
    @Nullable public PluginConfig findById(@NonNull Identifiable entity) {
        return findById(entity.getId());
    }

    /**
     * <p>Finds a plugin configuration by its ID.</p>
     * @param id the plugin configuration identifier (ID) to find
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return a {@link PluginConfig} object representing the plugin configuration with the specified ID, or null if not found.
     */
    @Nullable public PluginConfig findById(@NonNull String id) {

        var request = properties
                .newRequest(BASE_PATH.resolve("plugin_configs/" + id))
                .GET()
                .build();

        try {
            var response = executor.process(request);
            if (response.statusCode() == 404) {
                response.body().close();
                return null;
            }
            try (var body = response.body()) {
                return converter.convertValue(body, PluginConfig.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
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
                    .PUT(serializer.create(config))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            var response = executor.process(request);
            try (var body = response.body()) {
                return converter.convertValue(body, PluginConfig.class);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    /**
     * <p>Deletes a plugin configuration by its ID.</p>
     * @param entity the plugin configuration identifier (ID) to delete
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull Identifiable entity) {

        var request = properties
                .newRequest(BASE_PATH.resolve("plugin_configs/" + entity.getId()))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
