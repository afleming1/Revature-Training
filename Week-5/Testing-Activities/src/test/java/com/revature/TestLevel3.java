package com.revature;

import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestLevel3 {
    private static int count = 0;

    @BeforeAll
    public static void beforeAll() {
        count++;
    }

    @AfterAll
    public static void afterAll() {
        count++;
    }

    @BeforeEach
    public void beforeEach() {
        count++;
    }

    @AfterEach
    public void afterEach() {
        count++;
    }

    @Test
    @Order(1)
    public void firstTest() {
        Assertions.assertEquals(2, count);
    }

    @Test
    @Order(2)
    public void secondTest() {
        Assertions.assertEquals(4, count);
    }

    @Test
    @Order(3)
    public void thirdTest() {
        Assertions.assertEquals(6, count);
    }
}
