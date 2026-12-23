/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.api;

import static org.junit.jupiter.api.Assertions.*;

import com.gabiacloud.apisix.annotation.ApiSixTest;
import com.gabiacloud.apisix.exception.ApiSixException;
import com.gabiacloud.apisix.model.Service;
import com.gabiacloud.apisix.model.ServiceRequest;
import java.util.LinkedList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
class ServiceApiIntegrationTest {

    @Nested
    class CreateService {
        private ServiceApi api;

        private UpstreamApi upstreamApi;

        private Service service;

        private com.gabiacloud.apisix.model.Upstream upstream;

        @BeforeEach
        void beforeEach(ServiceApi api, UpstreamApi upstreamApi) {
            this.api = api;
            this.upstreamApi = upstreamApi;
            var upstreamRequest = com.gabiacloud.apisix.model.UpstreamRequest.builder()
                    .type("roundrobin")
                    .node("172.19.0.11:80", 1)
                    .build();
            this.upstream = upstreamApi.create(upstreamRequest);
        }

        @AfterEach
        void tearDown() {
            if (service != null) {
                try {
                    api.delete(service);
                } catch (ApiSixException ignored) {
                }
            }
            if (upstream != null) {
                try {
                    upstreamApi.delete(upstream);
                } catch (ApiSixException ignored) {
                }
            }
        }

        @Test
        @DisplayName("[성공] Service 생성")
        void createsService() {
            var request = ServiceRequest.builder()
                    .host("s3.kr.example.com")
                    .desc("test service")
                    .upstreamId(upstream.getId())
                    .build();
            service = api.create(request);
            assertNotNull(service);
        }
    }

    @Nested
    class ApplyServiceById {
        private static final String id = "test-service";

        private ServiceApi api;

        private UpstreamApi upstreamApi;

        private Service service;

        private com.gabiacloud.apisix.model.Upstream upstream;

        @BeforeEach
        void beforeEach(ServiceApi api, UpstreamApi upstreamApi) {
            this.api = api;
            this.upstreamApi = upstreamApi;
            var upstreamRequest = com.gabiacloud.apisix.model.UpstreamRequest.builder()
                    .type("roundrobin")
                    .node("172.19.0.11:80", 1)
                    .build();
            this.upstream = upstreamApi.create(upstreamRequest);
        }

        @AfterEach
        void tearDown() {
            if (service != null) {
                try {
                    api.delete(service);
                } catch (ApiSixException ignored) {
                }
            }
            if (upstream != null) {
                try {
                    upstreamApi.delete(upstream);
                } catch (ApiSixException ignored) {
                }
            }
        }

        @Test
        @DisplayName("[성공] ID로 Service 생성")
        void appliesServiceById() {
            var request = ServiceRequest.builder()
                    .host("s3.kr.example.com")
                    .desc("test service by id")
                    .upstreamId(upstream.getId())
                    .build();
            service = api.apply(id, request);
            assertNotNull(service);
        }
    }

    @Nested
    class FindServiceById {
        private ServiceApi api;

        private UpstreamApi upstreamApi;

        private Service service;

        private com.gabiacloud.apisix.model.Upstream upstream;

        @BeforeEach
        void beforeEach(ServiceApi api, UpstreamApi upstreamApi) {
            this.api = api;
            this.upstreamApi = upstreamApi;
            var upstreamRequest = com.gabiacloud.apisix.model.UpstreamRequest.builder()
                    .type("roundrobin")
                    .node("172.19.0.11:80", 1)
                    .build();
            this.upstream = upstreamApi.create(upstreamRequest);
            var request = ServiceRequest.builder()
                    .host("s3.kr.example.com")
                    .desc("find service by id")
                    .upstreamId(upstream.getId())
                    .build();
            this.service = api.create(request);
        }

        @AfterEach
        void afterEach() {
            if (service != null) {
                try {
                    api.delete(service);
                } catch (ApiSixException ignored) {
                }
            }
            if (upstream != null) {
                try {
                    upstreamApi.delete(upstream);
                } catch (ApiSixException ignored) {
                }
            }
        }

        @Test
        @DisplayName("[성공] ID로 Service 조회")
        void findsServiceById() {
            var result = api.findById(this.service);
            assertNotNull(result);
            assertEquals(service.getDesc(), result.getDesc());
        }
    }

    @Nested
    class GetAllServices {
        private ServiceApi api;

        private UpstreamApi upstreamApi;

        private List<Service> services = new LinkedList<>();

        private List<com.gabiacloud.apisix.model.Upstream> upstreams = new LinkedList<>();

        @BeforeEach
        void beforeEach(ServiceApi api, UpstreamApi upstreamApi) {
            this.api = api;
            this.upstreamApi = upstreamApi;
            var upstreamRequest1 = com.gabiacloud.apisix.model.UpstreamRequest.builder()
                    .type("roundrobin")
                    .node("172.19.0.11:80", 1)
                    .build();
            var upstream1 = upstreamApi.create(upstreamRequest1);
            upstreams.add(upstream1);
            var request1 = ServiceRequest.builder()
                    .host("s3.kr.example.com")
                    .desc("service1")
                    .upstreamId(upstream1.getId())
                    .build();
            services.add(api.create(request1));
            var upstreamRequest2 = com.gabiacloud.apisix.model.UpstreamRequest.builder()
                    .type("roundrobin")
                    .node("172.19.0.12:80", 2)
                    .build();
            var upstream2 = upstreamApi.create(upstreamRequest2);
            upstreams.add(upstream2);
            var request2 = ServiceRequest.builder()
                    .host("s3.kr.example.com")
                    .desc("service2")
                    .upstreamId(upstream2.getId())
                    .build();
            services.add(api.create(request2));
        }

        @AfterEach
        void afterEach() {
            for (var service : services) {
                try {
                    api.delete(service);
                } catch (ApiSixException ignored) {
                }
            }
            for (var upstream : upstreams) {
                try {
                    upstreamApi.delete(upstream);
                } catch (ApiSixException ignored) {
                }
            }
        }

        @Test
        @DisplayName("[성공] 전체 Service 조회")
        void findsAllServices() {
            var result = api.findAll();
            assertNotNull(result);
            assertTrue(result.spliterator().getExactSizeIfKnown() >= 2
                    || result.iterator().hasNext());
        }
    }

    @Nested
    class DeleteServiceById {
        private Service service;

        private ServiceApi api;

        private UpstreamApi upstreamApi;

        private com.gabiacloud.apisix.model.Upstream upstream;

        @BeforeEach
        void beforeEach(ServiceApi api, UpstreamApi upstreamApi) {
            this.api = api;
            this.upstreamApi = upstreamApi;
            var upstreamRequest = com.gabiacloud.apisix.model.UpstreamRequest.builder()
                    .type("roundrobin")
                    .node("172.19.0.11:80", 1)
                    .build();
            this.upstream = upstreamApi.create(upstreamRequest);
            var request = ServiceRequest.builder()
                    .host("s3.kr.example.com")
                    .desc("delete service by id")
                    .upstreamId(upstream.getId())
                    .build();
            this.service = api.create(request);
        }

        @AfterEach
        void afterEach() {
            if (upstream != null) {
                try {
                    upstreamApi.delete(upstream);
                } catch (ApiSixException ignored) {
                }
            }
        }

        @Test
        @DisplayName("[성공] ID로 Service 삭제")
        void deletesServiceById() {
            api.delete(service);
            assertNull(api.findById(service));
        }
    }
}
