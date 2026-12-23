/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.fixture;

import com.gabiacloud.apisix.property.ApiSixProperty;
import java.net.URI;
import java.time.Duration;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.Network;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.utility.DockerImageName;
import org.testcontainers.utility.MountableFile;

public final class ApiSixInfraExtension implements BeforeAllCallback {

    private static final String API_KEY = "edd1c9f034335f136f87ad84b625c8f1";

    private static final Network NETWORK = Network.newNetwork();

    private static final GenericContainer<?> ETCD = new GenericContainer<>(
                    DockerImageName.parse("quay.io/coreos/etcd:v3.5.18"))
            .withNetwork(NETWORK)
            .withNetworkAliases("etcd")
            .withCommand(
                    "etcd",
                    "--name",
                    "etcd",
                    "--data-dir",
                    "/etcd-data",
                    "--advertise-client-urls",
                    "http://etcd:2379",
                    "--listen-client-urls",
                    "http://0.0.0.0:2379",
                    "--initial-advertise-peer-urls",
                    "http://etcd:2380",
                    "--listen-peer-urls",
                    "http://0.0.0.0:2380",
                    "--initial-cluster",
                    "etcd=http://etcd:2380",
                    "--initial-cluster-state",
                    "new")
            .waitingFor(Wait.forHttp("/health").forPort(2379).forStatusCode(200))
            .withExposedPorts(2379)
            .withStartupTimeout(Duration.ofSeconds(120));

    private static final GenericContainer<?> APISIX = new GenericContainer<>(
                    DockerImageName.parse("apache/apisix:3.14.1-debian"))
            .withNetwork(NETWORK)
            .dependsOn(ETCD)
            .withCopyToContainer(
                    MountableFile.forClasspathResource("com/gabiacloud/apisix/fixture/apisix-config.yaml"),
                    "/usr/local/apisix/conf/config.yaml")
            .waitingFor(Wait.forHttp("/apisix/admin/routes")
                    .forPort(9180)
                    .withHeader("X-API-KEY", API_KEY)
                    .forStatusCode(200))
            .withExposedPorts(9180)
            .withStartupTimeout(Duration.ofSeconds(120));

    @Override
    public void beforeAll(ExtensionContext context) {
        var store = context.getStore(ExtensionContext.Namespace.GLOBAL);

        ApiSixProperty property;
        if (Boolean.parseBoolean(DotenvExtension.get("USE_EXTERNAL_APISIX"))) {
            property = new ApiSixProperty(
                    URI.create(DotenvExtension.get("TEST_APISIX_HOST")), DotenvExtension.get("TEST_APISIX_APIKEY"));
        } else {
            APISIX.start();
            var host = APISIX.getHost();
            var port = APISIX.getMappedPort(9180);
            property = new ApiSixProperty(URI.create(String.format("http://%s:%d", host, port)), API_KEY);
        }

        store.put(ApiSixProperty.class, property);
    }
}
