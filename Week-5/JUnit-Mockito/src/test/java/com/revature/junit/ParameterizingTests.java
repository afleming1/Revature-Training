package com.revature.junit;

import com.revature.Greeter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;

public class ParameterizingTests {
    /*
        When you need to make multiple happy / sad path tests that perform the same actions but change the inputs,
        you should parameterize your tests. JUnit has built-in tools for assisting with this process
     */

    private Greeter greeter;

    @BeforeEach
    public void setup() {
        greeter = new Greeter();
    }

    /**
     * It is recommended to match the column names, but the names do not need to match. What does
     * need to match is the order the parameters are declared in: they must match your csv
     */
    @ParameterizedTest
    @CsvFileSource(resources = {"/testData/Names.csv"}, numLinesToSkip = 1)
    @CsvSource({"3,John,Hello John", "4,Jane,Hello Jane"})
    public void parameterizedTest(int run, String name, String expectedOutput) {
        System.out.println("Running test " + run);

        String result = greeter.greet(name);

        Assertions.assertEquals(expectedOutput, result);
    }
}
