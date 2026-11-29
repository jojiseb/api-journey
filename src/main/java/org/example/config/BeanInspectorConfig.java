package org.example.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class BeanInspectorConfig {

    @Bean
    public CommandLineRunner inspectBeans(ApplicationContext context) {
        return args -> {
            System.out.println("Total Beans in container : "+context.getBeanDefinitionCount());

            Arrays.stream(context.getBeanDefinitionNames())
                    .filter(name -> name.toLowerCase().contains("task")
                    || name.toLowerCase().contains("security")
                    || name.toLowerCase().contains("password"))
                    .sorted()
                    .forEach(name -> System.out.println(" - Bean: "+name));
        };
    }

}
