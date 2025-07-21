package com.gabia.cloud.apisix.component;

import com.fasterxml.jackson.databind.JsonNode;
import com.gabia.cloud.apisix.property.ApiSixProperty;
import com.gabia.cloud.apisix.util.QueryStringUtil;
import java.net.URI;
import java.net.http.HttpResponse;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class ApisixResponseIterable implements Iterable<JsonNode> {

    private final ApiSixProperty property;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final URI uri;

    private final int pageSize;

    public ApisixResponseIterable(
            @NonNull ApiSixProperty property, @NonNull ApiSixRequestExecutor executor, @NonNull URI uri) {
        this(property, executor, uri, 100); // Default page size is 1000
    }

    @Override
    public Iterator<JsonNode> iterator() {
        return new ApisixIterator(property, executor, uri, pageSize);
    }

    private static final class ApisixIterator implements Iterator<JsonNode> {

        private final ApiSixProperty property;

        private final ApiSixRequestExecutor executor;

        private final URI uri;

        private final int pageSize;

        private Iterator<JsonNode> curr;

        private int currentPage = 1;

        public ApisixIterator(
                @NonNull ApiSixProperty property,
                @NonNull ApiSixRequestExecutor executor,
                @NonNull URI uri,
                int pageSize) {
            this.property = property;
            this.executor = executor;
            this.uri = uri;
            this.pageSize = pageSize;

            fetch(QueryStringUtil.addQueryString(uri, Map.of("page", "1", "page_size", String.valueOf(pageSize))));
        }

        @Override
        public boolean hasNext() {
            return curr.hasNext();
        }

        @Override
        public JsonNode next() {
            var item = curr.next();

            if (!curr.hasNext()) {
                currentPage++;
                var nextUri = QueryStringUtil.addQueryString(
                        uri, Map.of("page", String.valueOf(currentPage), "page_size", String.valueOf(pageSize)));

                fetch(nextUri);
            }

            return item;
        }

        private void fetch(URI uri) {
            var request = property.newRequest(uri).GET().build();

            HttpResponse<JsonNode> response;
            try {
                response = executor.process(request);
            } catch (NoSuchElementException e) {
                curr = Collections.emptyIterator();
                return;
            }

            if (response.body().get("list").isObject()) {
                curr = Collections.emptyIterator();
                return;
            }

            curr = response.body().get("list").elements();
        }
    }
}
