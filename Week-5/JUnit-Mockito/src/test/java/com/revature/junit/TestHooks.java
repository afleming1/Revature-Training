package com.revature.junit;

import org.junit.jupiter.api.*;

public class TestHooks {
    /*
        JUnit supports before / after all and before / after each test hooks. These hooks are scoped to the class they are defined in
     */

    @BeforeAll
    public static void oneTimeSetup() {
        System.out.println("This startup runs once before all tests");
    }

    @BeforeEach
    public void eachTestSetup() {
        System.out.println("This runs before each test");
    }

    @Test
    public void ourTest() {
        System.out.println("This is our actual test");
    }

    @AfterEach
    public void eachTestCleanup() {
        System.out.println("This runs after each test");
    }

    @AfterAll
    public static void oneTimeTeardown() {
        System.out.println("This teardown runs once after all tests");
    }
}
