package dev.voxelplatform.core;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.nio.file.Path;

public final class JsonFiles {
    private JsonFiles() {}

    public static final ObjectMapper MAPPER = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT)
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

    public static <T> T read(Path path, Class<T> type) {
        try {
            return MAPPER.readValue(path.toFile(), type);
        } catch (Exception exception) {
            throw new IllegalStateException("Could not read JSON file: " + path, exception);
        }
    }

    public static void write(Path path, Object value) {
        try {
            MAPPER.writeValue(path.toFile(), value);
        } catch (Exception exception) {
            throw new IllegalStateException("Could not write JSON file: " + path, exception);
        }
    }
}
