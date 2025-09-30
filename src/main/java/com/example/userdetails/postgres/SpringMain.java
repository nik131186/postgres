package com.example.userdetails.postgres;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class SpringMain {

    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
        new SpringApplicationBuilder(SpringMain.class)
                //.web(WebApplicationType.NONE)
                .run(args);
    }
}
