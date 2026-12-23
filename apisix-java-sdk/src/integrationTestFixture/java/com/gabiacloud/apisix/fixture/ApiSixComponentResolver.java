/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.fixture;

import com.gabiacloud.apisix.api.ConsumerApi;
import com.gabiacloud.apisix.api.ConsumerGroupApi;
import com.gabiacloud.apisix.api.CredentialApi;
import com.gabiacloud.apisix.api.GlobalRuleApi;
import com.gabiacloud.apisix.api.PluginConfigApi;
import com.gabiacloud.apisix.api.PluginMetadataApi;
import com.gabiacloud.apisix.api.RouteApi;
import com.gabiacloud.apisix.api.ServiceApi;
import com.gabiacloud.apisix.api.UpstreamApi;
import com.gabiacloud.apisix.component.ApiSixRequestExecutor;
import com.gabiacloud.apisix.component.ApisixRequestProcessor;
import com.gabiacloud.apisix.component.DefaultApisixRequestProcessor;
import com.gabiacloud.apisix.component.ErrorMessageResolver;
import com.gabiacloud.apisix.component.RequestBodySerializer;
import com.gabiacloud.apisix.component.ResponseBodyConverter;
import com.gabiacloud.apisix.property.ApiSixProperty;
import java.net.http.HttpClient;
import java.util.Set;
import java.util.function.Supplier;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.api.extension.ParameterResolver;

public final class ApiSixComponentResolver implements BeforeAllCallback, ParameterResolver {

    private static final Set<Class<?>> SUPPORTED_TYPES = Set.of(
            ApiSixProperty.class,
            ApiSixRequestExecutor.class,
            // Api
            ConsumerApi.class,
            ConsumerGroupApi.class,
            CredentialApi.class,
            RouteApi.class,
            ServiceApi.class,
            UpstreamApi.class,
            PluginConfigApi.class,
            GlobalRuleApi.class,
            PluginMetadataApi.class);

    @Override
    public void beforeAll(ExtensionContext context) {
        var globalStore = context.getStore(ExtensionContext.Namespace.GLOBAL);

        var property = globalStore.get(ApiSixProperty.class, ApiSixProperty.class);
        assert property != null;

        var serializer = globalStore.get(RequestBodySerializer.class, RequestBodySerializer.class);
        assert serializer != null;

        var converter = globalStore.get(ResponseBodyConverter.class, ResponseBodyConverter.class);
        assert converter != null;

        var processor = globalStore.computeIfAbsent(
                ApisixRequestProcessor.class,
                ignored -> new DefaultApisixRequestProcessor((Supplier<HttpClient>) HttpClient::newHttpClient),
                ApisixRequestProcessor.class);

        var errorMessageResolver = globalStore.get(ErrorMessageResolver.class, ErrorMessageResolver.class);
        assert errorMessageResolver != null;

        var executor = globalStore.computeIfAbsent(
                ApiSixRequestExecutor.class,
                ignored -> new ApiSixRequestExecutor(processor, errorMessageResolver),
                ApiSixRequestExecutor.class);

        var consumerGroupApi = new ConsumerGroupApi(property, executor, serializer, converter);
        globalStore.put(ConsumerGroupApi.class, consumerGroupApi);

        var consumerApi = new ConsumerApi(property, executor, serializer, converter);
        globalStore.put(ConsumerApi.class, consumerApi);

        var credentialApi = new CredentialApi(property, executor, serializer, converter);
        globalStore.put(CredentialApi.class, credentialApi);

        var routeApi = new RouteApi(property, executor, serializer, converter);
        globalStore.put(RouteApi.class, routeApi);

        var serviceApi = new ServiceApi(property, executor, serializer, converter);
        globalStore.put(ServiceApi.class, serviceApi);

        var upstreamApi = new UpstreamApi(property, executor, serializer, converter);
        globalStore.put(UpstreamApi.class, upstreamApi);

        var pluginConfigApi = new PluginConfigApi(property, executor, serializer, converter);
        globalStore.put(PluginConfigApi.class, pluginConfigApi);

        var globalRuleApi = new GlobalRuleApi(property, executor, serializer, converter);
        globalStore.put(GlobalRuleApi.class, globalRuleApi);

        var pluginMetadataApi = new PluginMetadataApi(property, executor, serializer, converter);
        globalStore.put(PluginMetadataApi.class, pluginMetadataApi);
    }

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext)
            throws ParameterResolutionException {
        return SUPPORTED_TYPES.contains(parameterContext.getParameter().getType());
    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext)
            throws ParameterResolutionException {
        var store = extensionContext.getStore(ExtensionContext.Namespace.GLOBAL);
        return store.get(parameterContext.getParameter().getType());
    }
}
