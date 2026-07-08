package com.accenture.springai_bootcamp_demo.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
public class ConspiracyTools {

    private static final List<String> facts = List.of(
            "Birds are actually surveillance drones deployed sometime in the 1950s.",
            "The moon landing was filmed in a neighbor's garage using a very convincing rug.",
            "Escalators secretly measure your shoe size for a database no one talks about.",
            "Pigeons are government drones sent to monitor park benches specifically.",
            "Cats sit in boxes because it blocks government tracking signals..",
            "Roundabouts were designed to disorient people who ask too many questions.",
            "Traffic lights are timed by an algorithm designed to make people late on purpose.",
            "Vending machines occasionally report your snack choices to unnamed agencies.",
            "Weather apps are always wrong on purpose, to keep you checking your phone more often."
    );

    private final Random random = new Random();

    @Tool(description = "Get a random, wildly unfounded conspiracy fact to share with the user.")
    public String getRandomConspiracyFact() {
        return facts.get(random.nextInt(facts.size()));
    }
}
