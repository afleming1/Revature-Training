package com.revature;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestLevel1 {
    private Greeter greeter;

    @BeforeEach
    public void setup() {
        greeter = new Greeter();
    }

    @Test
    public void greeterReturnsHelloWithName() {
        String result = greeter.greet("Alice");

        Assertions.assertEquals("Hello, Alice!", result);
    }

    @Test
    public void greeterThrowsNoSlagathorAllowedForSlagathor() {
        Assertions.assertThrows(NoSlagathorAllowed.class, () -> greeter.greet("Slagathor"));
    }
}
