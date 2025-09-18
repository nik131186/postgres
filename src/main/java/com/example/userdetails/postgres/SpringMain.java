package com.example.userdetails.postgres;

import com.example.userdetails.postgres.controller.UserDetailsController;
import com.example.userdetails.postgres.doa.UserDetails;
import com.example.userdetails.postgres.service.UserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.core.env.Environment;

@ComponentScan(basePackageClasses = {UserDetailsController.class, UserDetails.class, UserDetailsService.class})
@SpringBootApplication
public class SpringMain {

    @Autowired
    private Environment env;

    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
            new SpringApplicationBuilder(SpringMain.class)
                    //.web(WebApplicationType.NONE)
                    .run(args);
        }
    }
