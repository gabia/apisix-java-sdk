/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.spring.boot.autoconfigure;

import com.fasterxml.jackson.databind.ObjectMapper;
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
import com.gabiacloud.apisix.jackson2.Jackson2ErrorMessageResolver;
import com.gabiacloud.apisix.jackson2.Jackson2ObjectMapperFactory;
import com.gabiacloud.apisix.jackson2.Jackson2RequestBodySerializer;
import com.gabiacloud.apisix.jackson2.Jackson2ResponseBodyConverter;
import com.gabiacloud.apisix.property.ApiSixProperty;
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
        return Jackson2ObjectMapperFactory.create();
    }

    @Bean
    @ConditionalOnMissingBean
    public RequestBodySerializer requestBodySerializer(@Qualifier("apiSixObjectMapper") ObjectMapper mapper) {
        return new Jackson2RequestBodySerializer(mapper);
    }

    @Bean
    @ConditionalOnMissingBean
    public ResponseBodyConverter responseBodyConverter(@Qualifier("apiSixObjectMapper") ObjectMapper mapper) {
        return new Jackson2ResponseBodyConverter(mapper);
    }

    @Bean
    @ConditionalOnMissingBean
    public ErrorMessageResolver errorMessageResolver(@Qualifier("apiSixObjectMapper") ObjectMapper mapper) {
        return new Jackson2ErrorMessageResolver(mapper);
    }

    @Bean
    @ConditionalOnMissingBean
    public ApisixRequestProcessor apisixRequestProcessor() {
        return new DefaultApisixRequestProcessor(java.net.http.HttpClient::newHttpClient);
    }

    @Bean
    @ConditionalOnMissingBean
    public ApiSixRequestExecutor apiSixRequestExecutor(
            ApisixRequestProcessor processor, ErrorMessageResolver resolver) {
        return new ApiSixRequestExecutor(processor, resolver);
    }

    @Bean
    @ConditionalOnMissingBean
    public ConsumerGroupApi consumerGroupApi(
            ApiSixProperty properties,
            ApiSixRequestExecutor executor,
            RequestBodySerializer serializer,
            ResponseBodyConverter converter) {
        return new ConsumerGroupApi(properties, executor, serializer, converter);
    }

    @Bean
    @ConditionalOnMissingBean
    public ConsumerApi consumerApi(
            ApiSixProperty properties,
            ApiSixRequestExecutor executor,
            RequestBodySerializer serializer,
            ResponseBodyConverter converter) {
        return new ConsumerApi(properties, executor, serializer, converter);
    }

    @Bean
    @ConditionalOnMissingBean
    public CredentialApi credentialApi(
            ApiSixProperty properties,
            ApiSixRequestExecutor executor,
            RequestBodySerializer serializer,
            ResponseBodyConverter converter) {
        return new CredentialApi(properties, executor, serializer, converter);
    }

    @Bean
    @ConditionalOnMissingBean
    public RouteApi routeApi(
            ApiSixProperty properties,
            ApiSixRequestExecutor executor,
            RequestBodySerializer serializer,
            ResponseBodyConverter converter) {
        return new RouteApi(properties, executor, serializer, converter);
    }

    @Bean
    @ConditionalOnMissingBean
    public ServiceApi serviceApi(
            ApiSixProperty properties,
            ApiSixRequestExecutor executor,
            RequestBodySerializer serializer,
            ResponseBodyConverter converter) {
        return new ServiceApi(properties, executor, serializer, converter);
    }

    @Bean
    @ConditionalOnMissingBean
    public UpstreamApi upstreamApi(
            ApiSixProperty properties,
            ApiSixRequestExecutor executor,
            RequestBodySerializer serializer,
            ResponseBodyConverter converter) {
        return new UpstreamApi(properties, executor, serializer, converter);
    }

    @Bean
    @ConditionalOnMissingBean
    public PluginConfigApi pluginConfigApi(
            ApiSixProperty properties,
            ApiSixRequestExecutor executor,
            RequestBodySerializer serializer,
            ResponseBodyConverter converter) {
        return new PluginConfigApi(properties, executor, serializer, converter);
    }

    @Bean
    @ConditionalOnMissingBean
    public GlobalRuleApi globalRuleApi(
            ApiSixProperty properties,
            ApiSixRequestExecutor executor,
            RequestBodySerializer serializer,
            ResponseBodyConverter converter) {
        return new GlobalRuleApi(properties, executor, serializer, converter);
    }

    @Bean
    @ConditionalOnMissingBean
    public PluginMetadataApi pluginMetadataApi(
            ApiSixProperty properties,
            ApiSixRequestExecutor executor,
            RequestBodySerializer serializer,
            ResponseBodyConverter converter) {
        return new PluginMetadataApi(properties, executor, serializer, converter);
    }
}
