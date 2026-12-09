package com.revature;

public class GreeterTwo {
    private Crafter crafter;

    public GreeterTwo(Crafter crafter) {
        this.crafter = crafter;
    }

    public String greet(String name) {
        if ("Slagathor".equals(name)) {
            throw new NoSlagathorException("Get out of here Slagathor!");
        }

        return crafter.craftResponse(name);
    }
}
