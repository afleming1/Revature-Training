package com.revature.junit.mockito;

import com.revature.Crafter;
import com.revature.GreeterTwo;
import com.revature.NoSlagathorException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class MockitoTestBasics {
    /*
        Most code you test will not exist in isolation: other code will be dependent on your test object, and / or your test object
        will depend on other parts of the codebase.
     */

    private GreeterTwo greeterTwo;
    private Crafter crafter;

    /*

        The code below is what we have done before, and it works, but it is not unit testing. Because GreeterTwo requires
        Crafter to work in order for its own method to function correctly, the test below is actually validating two
        methods: the Crafter craft method and the GreeterTwo greet method. This works, you can get meaningful information
        from this test, but it is not unit testing. It is integration testing.

        To make this a unit test, we need to mock the Crafter class so that we can stub its method calls

    @BeforeEach
    public void setup() {
        crafter = new Crafter();
        greeterTwo = new GreeterTwo(crafter);
    }

    @Test
    public void happyPathTest() {
        String result = greeterTwo.greet("Billy");

        Assertions.assertEquals("Hello Billy", result);
    }

     */

    @BeforeEach
    public void setup() {
        // Here we mock our Craft object. It will meet the type requirements to construct our GreeterTwo object, but it will have no real capability on its own
        crafter = Mockito.mock(Crafter.class);
        greeterTwo = new GreeterTwo(crafter);
    }

    /**
     * Whenever you use mock objects, you must tell Mockito what the result of the mock object's method calls are when they are expected to be utilized.
     * If you do not provide a result, then Mockito will return whatever the default value for the return type is
     */
    @Test
    public void happyPathTest() {
        /*
            Keep in mind your mock object maintains state - it keeps track of what response to give to specific method / argument calls. If you do not reset
            your mock object between tests that tracking will be maintained in each test. This becomes particularly problematic if you are trying to validate
            path of execution with Mockito
         */

        Mockito.when(crafter.craftResponse("Sally")).thenReturn("Well this is not the normal response");
        Mockito.when(crafter.craftResponse("Billy")).thenReturn("This is also not a normal response");

        String result = greeterTwo.greet("Sally");
        String result2 = greeterTwo.greet("Billy");

        Assertions.assertEquals("Well this is not the normal response", result);
        Assertions.assertEquals("This is also not a normal response", result2);
    }

    @Test
    public void happyPathNoStubbing() {
        // No Mockito instructions included, so when craftResponse is called as part of greet, it will return null
        String result = greeterTwo.greet("Sally");

        // Our assertion fails because "Hello Sally" != null
        Assertions.assertEquals("Hello Sally", result);
    }

    @Test
    public void throwingExceptionsWithMockito() {
        /*
            Here we tell Mockito to throw our custom exception in a situation that would normally not cause it. This shows how
            Mockito can make our mock objects stub their method results however we want, but the best practice is to make
            Mockito return results that would normally happen
         */

        Mockito.when(crafter.craftResponse("Timmy")).thenThrow(new NoSlagathorException("How did this happen? Timmy is not Slagathor!"));

        NoSlagathorException exception = Assertions.assertThrows(NoSlagathorException.class, () -> greeterTwo.greet("Timmy"));

        Assertions.assertEquals("How did this happen? Timmy is not Slagathor!", exception.getMessage());
    }

    @Test
    public void validatePathOfExecution() {
        Mockito.when(crafter.craftResponse("Sally")).thenReturn("Hello Sally");

        greeterTwo.greet("Sally");

        /*
            The code below tells Mockito to verify the crafter mock object by calling the method craftResponse with the argument "Sally"
            at least one time. If it did not, it throws an exception.
         */
        Mockito.verify(crafter, Mockito.atLeastOnce()).craftResponse("Sally");
    }
}
