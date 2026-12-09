package com.revature;

public class GreetingService {
    private final NameRepository nameRepository;

    public GreetingService(NameRepository nameRepository) {
        this.nameRepository = nameRepository;
    }

    public String greet(String name) {
        String greeting = nameRepository.findGreeting(name);

        return greeting != null ? greeting : "Hello, " + name + "!";
    }
}
