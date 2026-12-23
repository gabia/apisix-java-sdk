/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.util;

import com.gabiacloud.apisix.exception.ApiSixException;
import java.net.URI;
import java.util.regex.Pattern;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NonNull;

// 인코딩 대신 거부한다. APISIX 나 앞단 프록시가 %2F, %2e%2e 를 디코딩할 수 있다.
/**
 * <p>Builds APISIX Admin API paths from identifiers.</p>
 * <p>Identifiers must each form a single path segment; any other value is rejected with {@link ApiSixException}
 * before a request is built.</p>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AdminPathUtil {

    private static final String BASE = "/apisix/admin/";

    private static final Pattern ID = Pattern.compile("^[a-zA-Z0-9._-]{1,64}$");

    private static final Pattern USERNAME = Pattern.compile("^[a-zA-Z0-9_-]+$");

    /**
     * <p>Returns the Admin API path of a resource collection.</p>
     * @param resource the collection name, such as {@code routes}
     * @return the relative URI {@code /apisix/admin/{resource}}
     */
    @NonNull public static URI collection(@NonNull String resource) {
        return URI.create(BASE + resource);
    }

    /**
     * <p>Returns the Admin API path of a single resource.</p>
     * @param resource the collection name, such as {@code routes}
     * @param id a single path segment matching the APISIX id schema ({@code [a-zA-Z0-9._-]{1,64}}, not {@code .} or {@code ..})
     * @throws ApiSixException if {@code id} is not accepted
     * @return the relative URI {@code /apisix/admin/{resource}/{id}}
     */
    @NonNull public static URI resource(@NonNull String resource, @NonNull String id) {
        return URI.create(BASE + resource + "/" + requireId(id));
    }

    /**
     * <p>Returns the Admin API path of a consumer.</p>
     * @param username a single path segment matching the APISIX consumer username schema ({@code [a-zA-Z0-9_-]+})
     * @throws ApiSixException if {@code username} is not accepted
     * @return the relative URI {@code /apisix/admin/consumers/{username}}
     */
    @NonNull public static URI consumer(@NonNull String username) {
        return URI.create(BASE + "consumers/" + requireUsername(username));
    }

    /**
     * <p>Returns the Admin API path of a plugin metadata.</p>
     * @param name the plugin name, a single path segment matching the APISIX id schema ({@code [a-zA-Z0-9._-]{1,64}}, not {@code .} or {@code ..})
     * @throws ApiSixException if {@code name} is not accepted
     * @return the relative URI {@code /apisix/admin/plugin_metadata/{name}}
     */
    @NonNull public static URI pluginMetadata(@NonNull String name) {
        return resource("plugin_metadata", name);
    }

    /**
     * <p>Returns the Admin API path of a consumer's credential collection.</p>
     * @param username a single path segment matching the APISIX consumer username schema ({@code [a-zA-Z0-9_-]+})
     * @throws ApiSixException if {@code username} is not accepted
     * @return the relative URI {@code /apisix/admin/consumers/{username}/credentials}
     */
    @NonNull public static URI credentials(@NonNull String username) {
        return URI.create(BASE + "consumers/" + requireUsername(username) + "/credentials");
    }

    /**
     * <p>Returns the Admin API path of a consumer's credential.</p>
     * @param username a single path segment matching the APISIX consumer username schema ({@code [a-zA-Z0-9_-]+})
     * @param id a single path segment matching the APISIX id schema ({@code [a-zA-Z0-9._-]{1,64}}, not {@code .} or {@code ..})
     * @throws ApiSixException if {@code username} or {@code id} is not accepted
     * @return the relative URI {@code /apisix/admin/consumers/{username}/credentials/{id}}
     */
    @NonNull public static URI credential(@NonNull String username, @NonNull String id) {
        return URI.create(BASE + "consumers/" + requireUsername(username) + "/credentials/" + requireId(id));
    }

    @NonNull private static String requireUsername(@NonNull String username) {
        if (!USERNAME.matcher(username).matches()) {
            throw new ApiSixException("Invalid username: " + username);
        }
        return username;
    }

    @NonNull private static String requireId(@NonNull String id) {
        if (!ID.matcher(id).matches() || id.equals(".") || id.equals("..")) {
            throw new ApiSixException("Invalid identifier: " + id);
        }
        return id;
    }
}
