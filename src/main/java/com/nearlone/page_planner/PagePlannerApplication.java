package com.nearlone.page_planner;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.nearlone.page_planner.*.mapper")
public class PagePlannerApplication {

    public static void main(String[] args) {
        SpringApplication.run(PagePlannerApplication.class, args);
    }

}
