package com.indivaragroup.exam;

import com.indivaragroup.exam.model.UserSession;
import com.indivaragroup.exam.service.GreetingService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.indivaragroup.exam.service.AnimalService;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(DemoApplication.class, args);

		GreetingService greetingService = context.getBean(GreetingService.class);

		System.out.println("Challenge pertama :");
		System.out.println(greetingService.sayHello());

        System.out.println("Challenge kedua :");
        greetingService.greet();

		AnimalService animalService = context.getBean(AnimalService.class);
		System.out.println("Challenge ketiga (@Primary) :");
		animalService.speak();

		System.out.println("Challenge keempat :");
		UserSession sessionOne = context.getBean(UserSession.class);
		UserSession sessionTwo = context.getBean(UserSession.class);
		System.out.println(sessionOne == sessionTwo);

		System.out.println("Challenge kelima :");
		String appName = context.getBean("applicationName", String.class);
		System.out.println(appName);
	}

}
