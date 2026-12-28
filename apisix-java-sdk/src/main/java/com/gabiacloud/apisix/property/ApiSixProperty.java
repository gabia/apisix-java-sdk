/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.property;

import com.gabiacloud.apisix.exception.ApiSixException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.time.Duration;
import java.util.Arrays;
import java.util.Objects;
import lombok.Builder;
import lombok.Getter;
import org.jspecify.annotations.NonNull;

@Getter
public final class ApiSixProperty {

    public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    private static final String ADMIN_PATH = "/apisix/admin/";

    @NonNull private final URI host;

    @NonNull private final String apiKey;

    @NonNull private final Duration timeout;

    public ApiSixProperty(@NonNull URI host, @NonNull String apiKey) {
        this(host, apiKey, DEFAULT_TIMEOUT);
    }

    @Builder
    public ApiSixProperty(@NonNull URI host, @NonNull String apiKey, @NonNull Duration timeout) {
        this.host = host;
        this.apiKey = apiKey;
        this.timeout = timeout;
    }

    /**
     * <p>Creates a request builder for the Admin API carrying the {@code X-API-KEY} header.</p>
     * @param uri the Admin API URI, resolved against {@link #getHost()}
     * @throws ApiSixException if the resolved URI does not belong to {@link #getHost()} or is outside
     *     {@code /apisix/admin/}
     * @return a request builder for the resolved URI
     */
    public HttpRequest.@NonNull Builder newRequest(@NonNull URI uri) {
        var resolved = this.host.resolve(uri);
        requireAdminApi(resolved);

        return HttpRequest.newBuilder()
                .uri(resolved)
                .header("Accept", "application/json")
                .header("X-API-KEY", this.apiKey)
                .timeout(this.timeout);
    }

    private void requireAdminApi(@NonNull URI resolved) {
        var path = resolved.getRawPath();
        var valid = this.host.getScheme().equalsIgnoreCase(resolved.getScheme())
                && Objects.equals(this.host.getRawAuthority(), resolved.getRawAuthority())
                && resolved.getRawFragment() == null
                && path != null
                && path.startsWith(ADMIN_PATH)
                && !path.contains("%")
                && Arrays.stream(path.split("/")).noneMatch(segment -> segment.equals(".") || segment.equals(".."));

        if (!valid) {
            throw new ApiSixException("Request outside APISIX Admin API: " + resolved);
        }
    }
}
