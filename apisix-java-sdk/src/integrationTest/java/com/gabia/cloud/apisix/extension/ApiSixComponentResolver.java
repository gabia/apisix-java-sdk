package com.gabia.cloud.apisix.extension;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.gabia.cloud.apisix.api.ConsumerApi;
import com.gabia.cloud.apisix.api.ConsumerGroupApi;
import com.gabia.cloud.apisix.api.CredentialApi;
import com.gabia.cloud.apisix.api.GlobalRuleApi;
import com.gabia.cloud.apisix.api.PluginConfigApi;
import com.gabia.cloud.apisix.api.PluginMetadataApi;
import com.gabia.cloud.apisix.api.RouteApi;
import com.gabia.cloud.apisix.api.ServiceApi;
import com.gabia.cloud.apisix.api.UpstreamApi;
import com.gabia.cloud.apisix.component.ApiSixRequestExecutor;
import com.gabia.cloud.apisix.component.DefaultApisixRequestProcessor;
import com.gabia.cloud.apisix.component.PluginConfigurationModule;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.net.http.HttpClient;
import java.util.Set;
import java.util.function.Supplier;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.api.extension.ParameterResolver;

public final class ApiSixComponentResolver implements BeforeAllCallback, ParameterResolver {

    private static final ExtensionContext.Namespace NAMESPACE =
            ExtensionContext.Namespace.create(ApiSixInfraExtension.class);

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
        var store = context.getRoot().getStore(NAMESPACE);

        var property = store.get(ApiSixProperty.class, ApiSixProperty.class);

        var clientFactory = (Supplier<HttpClient>) HttpClient::newHttpClient;

        var mapper = new ObjectMapper();
        mapper.findAndRegisterModules();
        mapper.setDefaultPropertyInclusion(JsonInclude.Include.NON_EMPTY);
        mapper.registerModule(new PluginConfigurationModule());
        mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        mapper.setDefaultSetterInfo(JsonSetter.Value.forValueNulls(Nulls.AS_EMPTY));

        var executor = new ApiSixRequestExecutor(mapper, new DefaultApisixRequestProcessor(clientFactory));
        store.put(ApiSixRequestExecutor.class, executor);

        var consumerGroupApi = new ConsumerGroupApi(property, mapper, executor);
        store.put(ConsumerGroupApi.class, consumerGroupApi);

        var consumerApi = new ConsumerApi(property, mapper, executor);
        store.put(ConsumerApi.class, consumerApi);

        var credentialApi = new CredentialApi(property, mapper, executor);
        store.put(CredentialApi.class, credentialApi);

        var routeApi = new RouteApi(property, mapper, executor);
        store.put(RouteApi.class, routeApi);

        var serviceApi = new ServiceApi(property, mapper, executor);
        store.put(ServiceApi.class, serviceApi);

        var upstreamApi = new UpstreamApi(property, mapper, executor);
        store.put(UpstreamApi.class, upstreamApi);

        var pluginConfigApi = new PluginConfigApi(property, mapper, executor);
        store.put(PluginConfigApi.class, pluginConfigApi);

        var globalRuleApi = new GlobalRuleApi(property, mapper, executor);
        store.put(GlobalRuleApi.class, globalRuleApi);

        var pluginMetadataApi = new PluginMetadataApi(property, mapper, executor);
        store.put(PluginMetadataApi.class, pluginMetadataApi);
    }

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext)
            throws ParameterResolutionException {
        return SUPPORTED_TYPES.contains(parameterContext.getParameter().getType());
    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext)
            throws ParameterResolutionException {
        var store = extensionContext.getRoot().getStore(NAMESPACE);
        return store.get(parameterContext.getParameter().getType());
    }
}
