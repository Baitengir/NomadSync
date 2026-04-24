package org.example.nomadsync;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.nomadsync")
public class NomadSyncApplication {

    public static void main(String[] args) {
        SpringApplication.run(NomadSyncApplication.class, args);
    }

}
