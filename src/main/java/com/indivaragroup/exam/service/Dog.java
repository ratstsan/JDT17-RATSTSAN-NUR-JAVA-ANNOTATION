package com.indivaragroup.exam.service;

import com.indivaragroup.exam.model.Animal;
import org.springframework.stereotype.Component;

@Component
public class Dog implements Animal {
    @Override
    public String sound(){
        return "Woof";
    }
}
