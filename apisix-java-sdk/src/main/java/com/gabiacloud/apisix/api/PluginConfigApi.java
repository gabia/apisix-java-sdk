/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.api;

import com.gabiacloud.apisix.component.ApiSixRequestExecutor;
import com.gabiacloud.apisix.component.ApisixResponseIterable;
import com.gabiacloud.apisix.component.RequestBodySerializer;
import com.gabiacloud.apisix.component.ResponseBodyConverter;
import com.gabiacloud.apisix.exception.ApiSixException;
import com.gabiacloud.apisix.model.Identifiable;
import com.gabiacloud.apisix.model.PluginConfig;
import com.gabiacloud.apisix.model.PluginConfigRequest;
import com.gabiacloud.apisix.property.ApiSixProperty;
import com.gabiacloud.apisix.util.AdminPathUtil;
import java.io.IOException;
import java.net.http.HttpRequest;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

@AllArgsConstructor
public final class PluginConfigApi {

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
                properties, executor, converter, AdminPathUtil.collection("plugin_configs"), PluginConfig.class);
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
                .newRequest(AdminPathUtil.resource("plugin_configs", id))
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
                    .newRequest(AdminPathUtil.resource("plugin_configs", id))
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
                .newRequest(AdminPathUtil.resource("plugin_configs", entity.getId()))
                .DELETE()
                .build();

        try {
            executor.process(request).body().close();
        } catch (IOException e) {
            throw new ApiSixException(e);
        }
    }
}
