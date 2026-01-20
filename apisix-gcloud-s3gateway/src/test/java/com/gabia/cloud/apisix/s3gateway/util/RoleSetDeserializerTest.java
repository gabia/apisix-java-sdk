package com.gabia.cloud.apisix.s3gateway.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gabia.cloud.apisix.s3gateway.plugin.AwsSigv4AuthPluginConfiguration;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

final class RoleSetDeserializerTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    @DisplayName("배열 형태의 roles를 Set으로 역직렬화")
    void deserializesArrayIntoSet() throws Exception {
        String json = """
                {"roles":["read","write"]}
                """;

        var configuration = mapper.readValue(json, AwsSigv4AuthPluginConfiguration.class);

        assertEquals(Set.of("read", "write"), configuration.getRoles());
    }

    @Test
    @DisplayName("null 값의 roles는 null로 처리")
    void returnsNullWhenRolesIsNull() throws Exception {
        String json = """
                {"roles":null}
                """;

        var configuration = mapper.readValue(json, AwsSigv4AuthPluginConfiguration.class);

        assertNull(configuration.getRoles());
    }

    @Test
    @DisplayName("빈 object 형태의 roles는 빈 Set으로 처리")
    void returnsEmptySetForEmptyObject() throws Exception {
        String json = """
                {"roles":{}}
                """;

        var configuration = mapper.readValue(json, AwsSigv4AuthPluginConfiguration.class);

        assertNotNull(configuration.getRoles());
        assertTrue(configuration.getRoles().isEmpty());
    }

    @Test
    @DisplayName("빈 배열 형태의 roles는 빈 Set으로 처리")
    void returnsEmptySetForEmptyArray() throws Exception {
        String json = """
                {"roles":[]}
                """;

        var configuration = mapper.readValue(json, AwsSigv4AuthPluginConfiguration.class);

        assertNotNull(configuration.getRoles());
        assertTrue(configuration.getRoles().isEmpty());
    }
}
