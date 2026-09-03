package com.gabia.cloud.apisix.extension;

import com.gabia.cloud.apisix.property.ApiSixProperty;
import java.io.File;
import java.net.URI;
import java.time.Duration;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.testcontainers.containers.ComposeContainer;

public final class ApiSixInfraExtension implements BeforeAllCallback {

    private static final ExtensionContext.Namespace NAMESPACE =
            ExtensionContext.Namespace.create(ApiSixInfraExtension.class);
    private static final ComposeContainer containers = new ComposeContainer(
                    new File("src/integrationTest/resources/docker-compose.test.yml"))
            .withExposedService("apisix", 9180)
            .withStartupTimeout(Duration.ofSeconds(120));

    @Override
    public void beforeAll(ExtensionContext context) {
        var store = context.getRoot().getStore(NAMESPACE);

        ApiSixProperty property;
        if (Boolean.parseBoolean(DotenvExtension.get("USE_EXTERNAL_APISIX"))) {
            property = ApiSixProperty.builder()
                    .host(URI.create(DotenvExtension.get("TEST_APISIX_HOST")))
                    .apiKey(DotenvExtension.get("TEST_APISIX_APIKEY"))
                    .timeout(ApiSixProperty.DEFAULT_TIMEOUT)
                    .build();
        } else {
            containers.start();
            var host = containers.getServiceHost("apisix", 9180);
            var port = containers.getServicePort("apisix", 9180);
            property = ApiSixProperty.builder()
                    .host(URI.create(String.format("http://%s:%d", host, port)))
                    .apiKey("edd1c9f034335f136f87ad84b625c8f1")
                    .timeout(ApiSixProperty.DEFAULT_TIMEOUT)
                    .build();
        }

        store.put(ApiSixProperty.class, property);
    }
}
