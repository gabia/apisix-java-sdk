package com.gabia.cloud.apisix.jackson2.fixture;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.component.ErrorMessageResolver;
import com.gabia.cloud.apisix.component.RequestBodySerializer;
import com.gabia.cloud.apisix.component.ResponseBodyConverter;
import com.gabia.cloud.apisix.jackson2.Jackson2ErrorMessageResolver;
import com.gabia.cloud.apisix.jackson2.Jackson2ObjectMapperFactory;
import com.gabia.cloud.apisix.jackson2.Jackson2RequestBodySerializer;
import com.gabia.cloud.apisix.jackson2.Jackson2ResponseBodyConverter;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

public final class Jackson2ApiSixExtension implements BeforeAllCallback {

    private static final ExtensionContext.Namespace NAMESPACE =
            ExtensionContext.Namespace.create(Jackson2ApiSixExtension.class);

    @Override
    public void beforeAll(@NonNull ExtensionContext context) throws Exception {

        var store = context.getStore(NAMESPACE);

        var globalStore = context.getStore(ExtensionContext.Namespace.GLOBAL);

        var mapper = store.computeIfAbsent(
                ObjectMapper.class, ignored -> Jackson2ObjectMapperFactory.create(), ObjectMapper.class);

        globalStore.computeIfAbsent(ErrorMessageResolver.class, ignored -> new Jackson2ErrorMessageResolver(mapper));

        globalStore.computeIfAbsent(RequestBodySerializer.class, ignored -> new Jackson2RequestBodySerializer(mapper));

        globalStore.computeIfAbsent(ResponseBodyConverter.class, ignored -> new Jackson2ResponseBodyConverter(mapper));
    }
}
