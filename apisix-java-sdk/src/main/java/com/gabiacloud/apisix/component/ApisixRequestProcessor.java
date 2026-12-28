/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.component;

import java.io.IOException;
import java.io.InputStream;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Objects;
import java.util.function.Function;
import org.jspecify.annotations.NonNull;

public interface ApisixRequestProcessor {

    /**
     * <p>Apache APISIX에 대한 요청을 처리합니다.</p>
     *
     * @param request Http 요청
     * @return Http 응답
     * @throws IOException IO 예외
     * @throws InterruptedException 스레드 인터럽트 예외
     * @throws RuntimeException 기타 런타임 예외
     */
    @NonNull HttpResponse<InputStream> apply(@NonNull HttpRequest request) throws IOException, InterruptedException;

    /**
     * <p>{@link java.util.function.Function#compose(java.util.function.Function)}과 유사하게 Http 요청 전처리를 합성합니다.</p>
     *
     * @param before 전처리 함수
     * @return 전처리를 포함한 ApisixRequestProcessor
     */
    @NonNull default ApisixRequestProcessor compose(@NonNull Function<? super HttpRequest, ? extends HttpRequest> before) {
        Objects.requireNonNull(before);
        return request -> apply(before.apply(request));
    }

    /**
     * <p>{@link java.util.function.Function#andThen(java.util.function.Function)}과 유사하게 Http 응답 후처리를 합성합니다.</p>
     *
     * @param after 후처리 함수
     * @return 후처리를 포함한 ApisixRequestProcessor
     */
    @NonNull default ApisixRequestProcessor andThen(@NonNull ResponseTransformer after) {
        Objects.requireNonNull(after);
        return request -> after.transform(apply(request));
    }

    @FunctionalInterface
    interface ResponseTransformer {
        @NonNull HttpResponse<InputStream> transform(@NonNull HttpResponse<InputStream> response) throws IOException;
    }
}
