package com.example.Vaccination;

import java.util.Scanner;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class VaccinationApplication {

    public static void main(String[] args) {
        try (
                ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
                Scanner scanner = new Scanner(System.in)
        ) {
            new VaccinationWorkflow(context, scanner).run();
        }
    }
}
