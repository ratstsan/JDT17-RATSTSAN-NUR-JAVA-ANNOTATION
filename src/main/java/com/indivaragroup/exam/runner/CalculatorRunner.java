package com.indivaragroup.exam.runner;

import com.indivaragroup.exam.service.CalculatorService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CalculatorRunner implements CommandLineRunner {

    private final CalculatorService calculatorService;

    public CalculatorRunner(CalculatorService calculatorService){
        this.calculatorService = calculatorService;
    }

    @Override
    public void run(String... args) throws Exception{
        double firstNumber = 10;
        double secondNumber = 5;

        System.out.println("Challenge keenam :");
        System.out.printf("%.0f + %.0f = %.0f%n", firstNumber, secondNumber, calculatorService.add(firstNumber, secondNumber));
        System.out.printf("%.0f - %.0f = %.0f%n", firstNumber, secondNumber, calculatorService.subtract(firstNumber, secondNumber));
        System.out.printf("%.0f * %.0f = %.0f%n", firstNumber, secondNumber, calculatorService.multiply(firstNumber, secondNumber));
        System.out.printf("%.0f / %.0f = %.0f%n", firstNumber, secondNumber, calculatorService.divide(firstNumber, secondNumber));
    }
}
