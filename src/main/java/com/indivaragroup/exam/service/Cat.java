package com.indivaragroup.exam.service;

import com.indivaragroup.exam.model.Animal;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Cat implements Animal {
    @Override
    public String sound(){
        return "Meow";
    }
}
