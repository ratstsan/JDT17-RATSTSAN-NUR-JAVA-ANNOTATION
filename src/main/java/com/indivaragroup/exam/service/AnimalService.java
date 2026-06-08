package com.indivaragroup.exam.service;

import com.indivaragroup.exam.model.Animal;
import org.springframework.stereotype.Service;

@Service
public class AnimalService {
    private Animal animal;

    public AnimalService(Animal animal){
        this.animal = animal;
    }

    public void speak() {
        System.out.println("Suara hewan : " + animal.sound());
    }
}
