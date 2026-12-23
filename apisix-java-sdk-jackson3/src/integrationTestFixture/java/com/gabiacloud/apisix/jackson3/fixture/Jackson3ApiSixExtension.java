/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.jackson3.fixture;

import com.gabiacloud.apisix.component.ErrorMessageResolver;
import com.gabiacloud.apisix.component.RequestBodySerializer;
import com.gabiacloud.apisix.component.ResponseBodyConverter;
import com.gabiacloud.apisix.jackson3.Jackson3ErrorMessageResolver;
import com.gabiacloud.apisix.jackson3.Jackson3ObjectMapperFactory;
import com.gabiacloud.apisix.jackson3.Jackson3RequestBodySerializer;
import com.gabiacloud.apisix.jackson3.Jackson3ResponseBodyConverter;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import tools.jackson.databind.ObjectMapper;

public final class Jackson3ApiSixExtension implements BeforeAllCallback {

    private static final ExtensionContext.Namespace NAMESPACE =
            ExtensionContext.Namespace.create(Jackson3ApiSixExtension.class);

    @Override
    public void beforeAll(@NonNull ExtensionContext context) throws Exception {

        var store = context.getStore(NAMESPACE);

        var globalStore = context.getStore(ExtensionContext.Namespace.GLOBAL);

        var mapper = store.computeIfAbsent(
                ObjectMapper.class, ignored -> Jackson3ObjectMapperFactory.create(), ObjectMapper.class);

        globalStore.computeIfAbsent(ErrorMessageResolver.class, ignored -> new Jackson3ErrorMessageResolver(mapper));

        globalStore.computeIfAbsent(RequestBodySerializer.class, ignored -> new Jackson3RequestBodySerializer(mapper));

        globalStore.computeIfAbsent(ResponseBodyConverter.class, ignored -> new Jackson3ResponseBodyConverter(mapper));
    }
}
