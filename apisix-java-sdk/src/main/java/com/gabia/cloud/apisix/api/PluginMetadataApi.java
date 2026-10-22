package com.gabia.cloud.apisix.api;

import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.RequestBodySerializer;
import com.gabia.cloud.apisix.component.ResponseBodyConverter;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.plugin.PluginMetadataConfiguration;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class PluginMetadataApi {

    private static final URI BASE_PATH = URI.create("/apisix/admin/");

    @NonNull private final ApiSixProperty properties;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final RequestBodySerializer serializer;

    @NonNull private final ResponseBodyConverter converter;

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

        try {
            var response = executor.process(request);
            if (response.statusCode() == 404) {
                response.body().close();
                return null;
            }
            try (var body = response.body()) {
                return converter.convertValue(body, clazz);
            }
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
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
                    .PUT(serializer.create(metadata))
                    .build();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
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

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }

    public void delete(@NonNull PluginMetadataConfiguration metadata) {
        delete(metadata.getName());
    }
}
