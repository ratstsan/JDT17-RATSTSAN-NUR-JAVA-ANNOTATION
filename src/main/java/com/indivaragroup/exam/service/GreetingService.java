package com.indivaragroup.exam.service;

import org.springframework.stereotype.Component;

@Component
public class GreetingService {

    private final MessageService messageService;

    public GreetingService(MessageService messageService){
        this.messageService = messageService;
    }

    public String sayHello(){
        return "Hello Spring";
    }

    public void greet(){
        System.out.println(messageService.getMessage());
    }
}
