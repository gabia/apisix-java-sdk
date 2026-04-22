package com.gabia.cloud.apisix.spring.boot.autoconfigure;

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
import com.gabia.cloud.apisix.component.ApisixRequestProcessor;
import com.gabia.cloud.apisix.component.DefaultApisixRequestProcessor;
import com.gabia.cloud.apisix.component.PluginConfigurationModule;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(ApiSixSpringProperties.class)
public class ApiSixAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public ApiSixProperty apiSixProperty(ApiSixSpringProperties properties) {
        return new ApiSixProperty(properties.host(), properties.apiKey());
    }

    @Bean("apiSixObjectMapper")
    @ConditionalOnMissingBean(name = "apiSixObjectMapper")
    public ObjectMapper apiSixObjectMapper() {
        // APISIX SDK still depends on Jackson 2 APIs, so keep an isolated mapper on Spring Boot 4.
        var mapper = new ObjectMapper();
        mapper.findAndRegisterModules();
        mapper.setDefaultPropertyInclusion(JsonInclude.Include.NON_EMPTY);
        mapper.registerModule(new PluginConfigurationModule());
        mapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        mapper.setDefaultSetterInfo(JsonSetter.Value.forValueNulls(Nulls.AS_EMPTY));
        return mapper;
    }

    @Bean
    @ConditionalOnMissingBean
    public ApisixRequestProcessor apisixRequestProcessor() {
        return new DefaultApisixRequestProcessor(java.net.http.HttpClient::newHttpClient);
    }

    @Bean
    @ConditionalOnMissingBean
    public ApiSixRequestExecutor apiSixRequestExecutor(
            @Qualifier("apiSixObjectMapper") ObjectMapper mapper, ApisixRequestProcessor processor) {
        return new ApiSixRequestExecutor(mapper, processor);
    }

    @Bean
    @ConditionalOnMissingBean
    public ConsumerGroupApi consumerGroupApi(
            ApiSixProperty properties,
            @Qualifier("apiSixObjectMapper") ObjectMapper mapper,
            ApiSixRequestExecutor executor) {
        return new ConsumerGroupApi(properties, mapper, executor);
    }

    @Bean
    @ConditionalOnMissingBean
    public ConsumerApi consumerApi(
            ApiSixProperty properties,
            @Qualifier("apiSixObjectMapper") ObjectMapper mapper,
            ApiSixRequestExecutor executor) {
        return new ConsumerApi(properties, mapper, executor);
    }

    @Bean
    @ConditionalOnMissingBean
    public CredentialApi credentialApi(
            ApiSixProperty properties,
            @Qualifier("apiSixObjectMapper") ObjectMapper mapper,
            ApiSixRequestExecutor executor) {
        return new CredentialApi(properties, mapper, executor);
    }

    @Bean
    @ConditionalOnMissingBean
    public RouteApi routeApi(
            ApiSixProperty properties,
            @Qualifier("apiSixObjectMapper") ObjectMapper mapper,
            ApiSixRequestExecutor executor) {
        return new RouteApi(properties, mapper, executor);
    }

    @Bean
    @ConditionalOnMissingBean
    public ServiceApi serviceApi(
            ApiSixProperty properties,
            @Qualifier("apiSixObjectMapper") ObjectMapper mapper,
            ApiSixRequestExecutor executor) {
        return new ServiceApi(properties, mapper, executor);
    }

    @Bean
    @ConditionalOnMissingBean
    public UpstreamApi upstreamApi(
            ApiSixProperty properties,
            @Qualifier("apiSixObjectMapper") ObjectMapper mapper,
            ApiSixRequestExecutor executor) {
        return new UpstreamApi(properties, mapper, executor);
    }

    @Bean
    @ConditionalOnMissingBean
    public PluginConfigApi pluginConfigApi(
            ApiSixProperty properties,
            @Qualifier("apiSixObjectMapper") ObjectMapper mapper,
            ApiSixRequestExecutor executor) {
        return new PluginConfigApi(properties, mapper, executor);
    }

    @Bean
    @ConditionalOnMissingBean
    public GlobalRuleApi globalRuleApi(
            ApiSixProperty properties,
            @Qualifier("apiSixObjectMapper") ObjectMapper mapper,
            ApiSixRequestExecutor executor) {
        return new GlobalRuleApi(properties, mapper, executor);
    }

    @Bean
    @ConditionalOnMissingBean
    public PluginMetadataApi pluginMetadataApi(
            ApiSixProperty properties,
            @Qualifier("apiSixObjectMapper") ObjectMapper mapper,
            ApiSixRequestExecutor executor) {
        return new PluginMetadataApi(properties, mapper, executor);
    }
}
