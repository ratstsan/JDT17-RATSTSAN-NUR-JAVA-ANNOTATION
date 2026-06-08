package com.indivaragroup.exam.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    public double add(double firstNumber, double secondNumber){
        return firstNumber + secondNumber;
    }
    public double subtract(double firstNumber, double secondNumber){
        return firstNumber - secondNumber;
    }
    public double multiply(double firstNumber, double secondNumber){
        return firstNumber * secondNumber;
    }
    public double divide(double firstNumber, double secondNumber){
        if (secondNumber == 0){
            throw new IllegalArgumentException("Gak bisa dibagi 0!");
        }
        return firstNumber / secondNumber;
    }
}
