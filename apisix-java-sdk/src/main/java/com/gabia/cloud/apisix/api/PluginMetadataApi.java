package com.gabia.cloud.apisix.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.JacksonBodyPublisher;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.plugin.PluginMetadataConfiguration;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class PluginMetadataApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ObjectMapper mapper;

    @NonNull private final ApiSixRequestExecutor executor;

    /**
     * <p>Finds a plugin metadata by its ID.</p>
     * @param id the plugin metadata identifier (ID) to find
     * @param clazz the class type of the plugin metadata configuration
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     * @return the {@link PluginMetadataConfiguration} object corresponding to the given ID, or null if not found.
     */
    @Nullable public <T extends PluginMetadataConfiguration> T findById(@NonNull String id, @NonNull Class<T> clazz) {
        var request = properties
                .newRequest(BASE_PATH.resolve("plugin_metadata/" + id))
                .GET()
                .build();

        var response = executor.process(request);

        if (response.statusCode() == 404) return null;

        var value = response.body().get("value");
        assert value != null;

        return mapper.convertValue(value, clazz);
    }

    /**
     * Applies (creates or updates) the given plugin metadata configuration.
     * @param metadata the plugin metadata configuration to apply
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void apply(@NonNull PluginMetadataConfiguration metadata) {
        HttpRequest request;
        try {
            request = properties
                    .newRequest(BASE_PATH.resolve("plugin_metadata/" + metadata.getName()))
                    .PUT(new JacksonBodyPublisher(mapper, metadata))
                    .build();
        } catch (JsonProcessingException e) {
            throw new ApiSixException(e);
        }

        executor.process(request);
    }

    /**
     * Deletes the plugin metadata with the specified ID.
     * @param id the identifier (ID) of the plugin metadata to delete
     * @throws ApiSixException if the request fails for any reason, including network issues or server errors
     */
    public void delete(@NonNull String id) {
        var request = properties
                .newRequest(BASE_PATH.resolve("plugin_metadata/" + id))
                .DELETE()
                .build();

        executor.process(request);
    }

    public void delete(@NonNull PluginMetadataConfiguration metadata) {
        delete(metadata.getName());
    }
}
