package com.gabia.cloud.apisix.s3gateway.util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.util.Set;

public final class RolesSetDeserializer extends JsonDeserializer<Set<String>> {

    @Override
    public Set<String> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext)
            throws IOException {
        JsonToken currentToken = jsonParser.currentToken();
        if (currentToken == null) {
            currentToken = jsonParser.nextToken();
        }

        if (currentToken == JsonToken.START_OBJECT) {
            JsonNode node = jsonParser.readValueAsTree();
            if (node.isObject() && node.isEmpty()) {
                return Set.of();
            }

            throw new RuntimeException("Expected empty object for roles set deserialization");
        }

        if (currentToken == JsonToken.VALUE_NULL) {
            return null;
        }

        return jsonParser.readValueAs(new TypeReference<Set<String>>() {});
    }
}
