package com.jiege.demo;

import jakarta.servlet.Filter;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.Map;

@SpringBootApplication
@MapperScan("com.jiege.demo.mapper")
public class SpringbootDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootDemoApplication.class, args);
    }
    @Bean
    public CommandLineRunner listFilters(ApplicationContext ctx) {
        return args -> {
            Map<String, Filter> filterMap = ctx.getBeansOfType(Filter.class);
            /*System.out.println("===== 所有 Filter =====");
            filterMap.forEach((name, filter) -> System.out.println(name + " -> " + filter.getClass().getName()));*/
        };
    }

}
