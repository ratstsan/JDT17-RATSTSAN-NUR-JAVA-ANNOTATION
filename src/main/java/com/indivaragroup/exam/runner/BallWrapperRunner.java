package com.indivaragroup.exam.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BallWrapperRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Challenge 10");

        Integer initialTotalBalls = 200;
        Integer nonBlueBalls = 2;

        Integer ballsToRemove = 100;

        Integer remainingTotalBalls = initialTotalBalls - ballsToRemove;
        Integer remainingBlueBalls = remainingTotalBalls - nonBlueBalls;

        Double blueBallPercentage = (remainingBlueBalls.doubleValue() / remainingTotalBalls.doubleValue()) * 100;

        System.out.println("Initial Total Balls : " + initialTotalBalls);
        System.out.println("Balls To Remove     : " + ballsToRemove);
        System.out.println("Remaining Total     : " + remainingTotalBalls);
        System.out.println("Remaining Blue      : " + remainingBlueBalls);

        System.out.printf("Final Blue Percentage: %.0f%%%n", blueBallPercentage);
    }
}