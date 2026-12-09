package com.revature.junit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * JUnit is the most popular testing framework for Java. It provides an easy to get into API for building your tests and also offers
 * a whole host of options for upgrading / enhancing your test suites. The basics of getting started with JUnit are simple:
 *      - Create a class to hold your tests (highly recommend naming it Test* or *Test)
 *      - Create your test methods by annotating them with @Test
 *      - Run your tests
 *      - Profit
 */
public class TestBasics {
    /**
     * This test passes because no unhandled exceptions are thrown. Note that this does not in itself mean that your code
     * works: you still need to build robust test cases to make sure your tests are providing you with meaningful feedback
     */
    @Test
    public void basicPassingTest() {
        System.out.println("This test passes because no exceptions are thrown");
    }

    @Test
    public void basicPassingTestWithAssertion() {
        Assertions.assertTrue(true);
    }

    /**
     * This test fails because there is an unhandled exception thrown. When running this test through an IDE, you will typically
     * see an "!" icon next to the failed test: this is a quick indicator that the test failed due to an unhandled exception, so
     * you should investigate the cause of that exception before worrying about whether your test object is producing the expected
     * results or not.
     */
    @Test
    public void basicFailingDueToUncaughtExceptionTest() {
        throw new RuntimeException("This test fails because there is an unhandled exception thrown");
    }

    /**
     * This test fails because the assertion returns a false value. (The helper methods in the Assertions class make logical checks).
     * When this happens, your editor will typically add an "x" icon next to the failed test to tell you the test failed specifically
     * due to your assertion not being met. This means your code was able to complete every step of the test case, but the expected result
     * was not achieved.
     */
    @Test
    public void basicFailingDueToAssertionErrorTest() {
        Assertions.fail("This test fails because the assertion returns false");
    }

    /**
     * You can disable tests if you know they are broken, work in progress, or any other reason you don't want the test to be run yet.
     * You can include a message provided in the test report.
     */
    @Test
    @Disabled("Disabling test for demonstration purposes")
    public void basicSkippedTest() {
        System.out.println("This test does not run because we skip it");
    }
}
