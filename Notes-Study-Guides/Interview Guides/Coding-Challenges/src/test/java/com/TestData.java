package com;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class TestData {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    private final List<Arguments> cases = new ArrayList<>();

    public static TestData add(Object... args) {
        return new TestData().then(args);
    }

    public TestData then(Object... args) {
        cases.add(Arguments.of(args));

        return this;
    }

    public Stream<Arguments> build() {
        return cases.stream();
    }

    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @ArgumentsSource(JsonProvider.class)
    public @interface Json {
        String value();
    }

    public static class JsonProvider implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
            Method testMethod = context.getRequiredTestMethod();
            Json annotation = testMethod.getAnnotation(Json.class);
            Class<?>[] paramTypes = testMethod.getParameterTypes();

            try (InputStream inputStream = TestData.class.getClassLoader().getResourceAsStream(annotation.value())) {
                if (inputStream == null) {
                    throw new IllegalArgumentException("File not found: " + annotation.value());
                }

                JsonNode root = MAPPER.readTree(inputStream);
                List<Arguments> arguments = new ArrayList<>();

                for (JsonNode row : root) {
                    Object[] parsedArgs = new Object[paramTypes.length];

                    for (int i = 0; i < paramTypes.length; i++) {
                        parsedArgs[i] = MAPPER.treeToValue(row.get(i), paramTypes[i]);
                    }

                    arguments.add(Arguments.of(parsedArgs));
                }

                return arguments.stream();
            }
        }
    }
}
