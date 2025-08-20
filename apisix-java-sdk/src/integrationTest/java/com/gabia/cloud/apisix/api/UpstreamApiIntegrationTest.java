package com.gabia.cloud.apisix.api;

import static org.junit.jupiter.api.Assertions.*;

import com.gabia.cloud.apisix.annotation.ApiSixTest;
import com.gabia.cloud.apisix.exception.ApiSixException;
import com.gabia.cloud.apisix.model.Upstream;
import com.gabia.cloud.apisix.model.UpstreamRequest;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@ApiSixTest
class UpstreamApiIntegrationTest {

    @Nested
    @DisplayName("[Success] Create Upstream")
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
        void test() {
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
    @DisplayName("[Success] Create Upstream by ID")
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
        void test() {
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
    @DisplayName("[Success] Find Upstream by ID")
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
        void test() {
            var result = api.findById(this.upstream);
            assertNotNull(result);
            assertEquals(upstream.getType(), result.getType());
            assertEquals(upstream.getNodes(), result.getNodes());
        }
    }

    @Nested
    @DisplayName("[Success] Get All Upstreams")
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
        void test() {
            var result = api.findAll();
            assertNotNull(result);
            assertTrue(result.spliterator().getExactSizeIfKnown() >= 2
                    || result.iterator().hasNext());
        }
    }

    @Nested
    @DisplayName("[Success] Delete Upstream by ID")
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
        void test() {
            api.delete(upstream);
            assertThrowsExactly(NoSuchElementException.class, () -> api.findById(upstream));
        }
    }
}
