/*
 * SPDX-FileCopyrightText: 2026 Gabia Inc.
 * SPDX-License-Identifier: Apache-2.0
 */

package com.gabiacloud.apisix.jackson2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.gabiacloud.apisix.plugin.CorsPluginConfiguration;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CorsPluginConfigurationTest {

    private final JsonMapper mapper = JsonMapper.builder()
            .serializationInclusion(JsonInclude.Include.NON_EMPTY)
            .propertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
            .addModule(new PluginConfigurationModule())
            .build();

    @Test
    @DisplayName("[성공] 빈 허용 헤더 목록을 빈 문자열로 직렬화")
    void testSerializeEmptyAllowHeaders() throws Exception {
        var cors = CorsPluginConfiguration.builder().allowHeaders("").build();

        var json = mapper.readTree(mapper.writeValueAsBytes(cors));

        assertEquals("", json.path("allow_headers").textValue(), "empty allow_headers should be preserved");
        assertFalse(json.has("expose_headers"), "unset expose_headers should be omitted");
    }

    @Test
    @DisplayName("[성공] 미지정 허용 헤더는 직렬화 대상에서 제외")
    void testSerializeWithoutAllowHeaders() throws Exception {
        var cors = CorsPluginConfiguration.builder().build();

        var json = mapper.readTree(mapper.writeValueAsBytes(cors));

        assertFalse(json.has("allow_headers"), "unset allow_headers should be omitted");
    }
}
