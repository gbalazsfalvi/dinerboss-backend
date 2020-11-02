package com.gergo.sb.dinnerboss.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jmx.JmxAutoConfiguration;

@SpringBootApplication(exclude = JmxAutoConfiguration.class)
public class DinnerBossApplication {
    public static void main(String[] args) {
        SpringApplication.run(DinnerBossApplication.class);
    }
}
