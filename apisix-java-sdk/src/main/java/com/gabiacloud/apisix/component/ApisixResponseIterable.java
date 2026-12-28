/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.component;

import com.gabiacloud.apisix.exception.ApiSixException;
import com.gabiacloud.apisix.property.ApiSixProperty;
import com.gabiacloud.apisix.util.QueryStringUtil;
import java.io.IOException;
import java.net.URI;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;

@AllArgsConstructor
public final class ApisixResponseIterable<T> implements Iterable<T> {

    private final ApiSixProperty property;

    @NonNull private final ApiSixRequestExecutor executor;

    @NonNull private final ResponseBodyConverter converter;

    @NonNull private final URI uri;

    @NonNull private final Class<T> clazz;

    private final int pageSize;

    public ApisixResponseIterable(
            @NonNull ApiSixProperty property,
            @NonNull ApiSixRequestExecutor executor,
            @NonNull ResponseBodyConverter converter,
            @NonNull URI uri,
            @NonNull Class<T> clazz) {
        this(property, executor, converter, uri, clazz, 100); // Default page size is 100
    }

    @Override
    public Iterator<T> iterator() {
        return new ApisixIterator<>(property, executor, converter, uri, clazz, pageSize);
    }

    private static final class ApisixIterator<T> implements Iterator<T> {

        private final ApiSixProperty property;

        private final ApiSixRequestExecutor executor;

        private final ResponseBodyConverter converter;

        private final URI uri;

        private final Class<T> clazz;

        private final int pageSize;

        private Iterator<T> curr;

        private int currentPage = 1;

        public ApisixIterator(
                @NonNull ApiSixProperty property,
                @NonNull ApiSixRequestExecutor executor,
                @NonNull ResponseBodyConverter converter,
                @NonNull URI uri,
                @NonNull Class<T> clazz,
                int pageSize) {
            this.property = property;
            this.executor = executor;
            this.converter = converter;
            this.uri = uri;
            this.clazz = clazz;
            this.pageSize = pageSize;

            fetch(QueryStringUtil.addQueryString(uri, Map.of("page", "1", "page_size", String.valueOf(pageSize))));
        }

        @Override
        public boolean hasNext() {
            return curr.hasNext();
        }

        @Override
        public T next() {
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

            try {
                var response = executor.process(request);

                if (response.statusCode() == 404) {
                    response.body().close();
                    curr = Collections.emptyIterator();
                    return;
                }

                try (var body = response.body()) {
                    List<T> values = converter.convertList(body, clazz);
                    curr = values.iterator();
                }
            } catch (IOException e) {
                throw new ApiSixException(e);
            }
        }
    }
}
