package com.aact.infraservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(exclude = {
        DataSourceAutoConfiguration.class
})
@ComponentScan(basePackages = {
        "com.aact.common.bean",
        "com.aact.common.secureBean",
        "com.aact.common.dbBean",
        "com.aact.common.capsBean",
        "com.aact.common.clientBean",
        "com.aact.common.clientService",
        "com.aact.infraservice",

})
@EnableScheduling
public class InfraServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(InfraServiceApplication.class, args);
    }
}
