package com.revature;

public class Greeter {
    public String greet(String name) {
        if ("Slagathor".equals(name)) {
            throw new NoSlagathorAllowed("Slagathor is not allowed!");
        }

        return "Hello, " + name + "!";
    }
}
