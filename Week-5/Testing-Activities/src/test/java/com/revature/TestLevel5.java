package com.revature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

public class TestLevel5 {
    private Greeter greeter;

    @BeforeEach
    public void setup() {
        greeter = new Greeter();
    }

    @ParameterizedTest
    @ValueSource(strings = {"Alice", "Bob", "Charlie"})
    public void greeterGreetsAnyName(String name) {
        String expectedGreeting = "Hello, " + name + "!";
        String actualGreeting = greeter.greet(name);

        Assertions.assertEquals(expectedGreeting, actualGreeting);
    }

    @ParameterizedTest
    @CsvSource({"'Alice', 'Hello, Alice!'", "'Bob', 'Hello, Bob!'"})
    public void greeterGreetsWithExpectedGreeting(String name, String expected) {
        String actualGreeting = greeter.greet(name);

        Assertions.assertEquals(expected, actualGreeting);
    }

    @ParameterizedTest
    @MethodSource("greetingProvider")
    public void greeterGreetsFromMethodSource(String name, String expected) {
        String actualGreeting = greeter.greet(name);

        Assertions.assertEquals(expected, actualGreeting);
    }

    @ParameterizedTest
    @CsvSource({"'Slagathor', 'Slagathor is not allowed!'"})
    public void greeterRefusesSlagathor(String name, String expectedMessage) {
        String exceptionMessage = Assertions.assertThrows(NoSlagathorAllowed.class, () -> greeter.greet(name)).getMessage();

        Assertions.assertEquals(expectedMessage, exceptionMessage);
    }

    private static Stream<Arguments> greetingProvider() {
        return Stream.of(
                Arguments.of("Charlie", "Hello, Charlie!"),
                Arguments.of("Diana", "Hello, Diana!")
        );
    }
}
