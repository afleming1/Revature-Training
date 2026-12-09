package com.revature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestLevel2 {
    @Test
    public void passingTest() {
        Assertions.assertTrue(true);
    }

    @Test
    public void failingTest() {
        Assertions.fail("This test fails!");
    }

    @Test
    public void erroringTest() {
        throw new RuntimeException("This test errors!");
    }
}
