/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.api;

import static org.junit.jupiter.api.Assertions.*;

import com.gabiacloud.apisix.annotation.ApiSixTest;
import com.gabiacloud.apisix.exception.ApiSixException;
import com.gabiacloud.apisix.model.Upstream;
import com.gabiacloud.apisix.model.UpstreamRequest;
import com.gabiacloud.apisix.property.ApiSixProperty;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
class UpstreamApiIntegrationTest {

    @Nested
    class CreateUpstream {
        private UpstreamApi api;

        private Upstream upstream;

        @BeforeEach
        void beforeEach(UpstreamApi api) {
            this.api = api;
        }

        @AfterEach
        void tearDown() {
            if (upstream == null) return;
            try {
                api.delete(upstream);
            } catch (ApiSixException ignored) {
            }
        }

        @Test
        @DisplayName("[성공] Upstream 생성")
        void createsUpstream() {
            var request = UpstreamRequest.builder()
                    .type("roundrobin")
                    .passHost("node")
                    .node("172.19.0.11:80", 1)
                    .node("172.19.0.12:80", 2)
                    .build();
            upstream = api.create(request);
            assertNotNull(upstream);
        }
    }

    @Nested
    class ApplyUpstreamById {
        private static final String id = "test-upstream";

        private UpstreamApi api;

        private Upstream upstream;

        @BeforeEach
        void beforeEach(UpstreamApi api) {
            this.api = api;
        }

        @AfterEach
        void tearDown() {
            if (upstream == null) return;
            try {
                api.delete(upstream);
            } catch (ApiSixException ignored) {
            }
        }

        @Test
        @DisplayName("[성공] ID로 Upstream 생성")
        void appliesUpstreamById() {
            var request = UpstreamRequest.builder()
                    .type("roundrobin")
                    .passHost("node")
                    .node("172.19.0.11:80", 1)
                    .node("172.19.0.12:80", 2)
                    .build();
            upstream = api.apply(id, request);
        }
    }

    @Nested
    class FindUpstreamById {
        private UpstreamApi api;

        private Upstream upstream;

        @BeforeEach
        void beforeEach(UpstreamApi api) {
            this.api = api;
            var request = UpstreamRequest.builder()
                    .type("roundrobin")
                    .node("172.19.0.11:80", 1)
                    .node("172.19.0.12:80", 2)
                    .build();
            this.upstream = api.create(request);
        }

        @AfterEach
        void afterEach() {
            if (upstream == null) return;
            try {
                api.delete(upstream);
            } catch (ApiSixException ignored) {
            }
        }

        @Test
        @DisplayName("[성공] ID로 Upstream 조회")
        void findsUpstreamById() {
            var result = api.findById(this.upstream);
            assertNotNull(result);
            assertEquals(upstream.getType(), result.getType());
            assertEquals(upstream.getNodes(), result.getNodes());
        }
    }

    @Nested
    class GetAllUpstreams {
        private UpstreamApi api;

        private List<Upstream> upstreams = new LinkedList<>();

        @BeforeEach
        void beforeEach(UpstreamApi api) {
            this.api = api;
            var request1 = UpstreamRequest.builder()
                    .type("roundrobin")
                    .node("172.19.0.11:80", 1)
                    .build();
            upstreams.add(api.create(request1));
            var request2 = UpstreamRequest.builder()
                    .type("roundrobin")
                    .node("172.19.0.12:80", 2)
                    .build();
            upstreams.add(api.create(request2));
        }

        @AfterEach
        void afterEach() {
            for (var upstream : upstreams) {
                try {
                    api.delete(upstream);
                } catch (ApiSixException ignored) {
                }
            }
        }

        @Test
        @DisplayName("[성공] 전체 Upstream 조회")
        void findsAllUpstreams() {
            var result = api.findAll();
            assertNotNull(result);
            assertTrue(result.spliterator().getExactSizeIfKnown() >= 2
                    || result.iterator().hasNext());
        }
    }

    @Nested
    class DeleteUpstreamById {
        private Upstream upstream;

        private UpstreamApi api;

        @BeforeEach
        void beforeEach(UpstreamApi api) {
            this.api = api;
            var request = UpstreamRequest.builder()
                    .type("roundrobin")
                    .node("172.19.0.11:80", 1)
                    .build();
            this.upstream = api.create(request);
        }

        @Test
        @DisplayName("[성공] ID로 Upstream 삭제")
        void deletesUpstreamById() {
            api.delete(upstream);
            assertNull(api.findById(upstream));
        }
    }

    @Nested
    class ApplyFoundUpstream {
        private static final String ID = "test-upstream-tls";

        private UpstreamApi api;

        private ApiSixProperty property;

        private Upstream upstream;

        @BeforeEach
        void beforeEach(UpstreamApi api, ApiSixProperty property) {
            this.api = api;
            this.property = property;
        }

        @AfterEach
        void tearDown() {
            if (upstream == null) return;
            try {
                api.delete(upstream);
            } catch (ApiSixException ignored) {
            }
        }

        @Test
        @DisplayName("[성공] tls.verify 없이 생성한 Upstream 을 조회 결과로 다시 적용, 저장된 값 유지")
        void keepsStoredTlsVerify() {
            StoredResource.write(property, "upstreams/" + ID, """
                    {"type":"roundrobin","scheme":"https","nodes":{"172.19.0.11:443":1},"tls":{}}
                    """);
            var before = StoredResource.read(property, "upstreams/" + ID);
            this.upstream = api.findById(ID);
            assertNotNull(upstream);

            api.apply(upstream, UpstreamRequest.from(upstream).name("updated").build());

            var after = StoredResource.read(property, "upstreams/" + upstream.getId());
            assertEquals(
                    "updated", Objects.requireNonNull(api.findById(upstream)).getName());
            assertEquals(before.field("verify"), after.field("verify"));
        }
    }
}
