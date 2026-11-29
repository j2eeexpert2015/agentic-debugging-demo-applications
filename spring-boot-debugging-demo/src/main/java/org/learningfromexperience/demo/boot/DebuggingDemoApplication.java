package org.learningfromexperience.demo.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.FullyQualifiedAnnotationBeanNameGenerator;

// Keep distinct bean names for the legacy and current demo packages.
@SpringBootApplication(nameGenerator = FullyQualifiedAnnotationBeanNameGenerator.class)
public class DebuggingDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DebuggingDemoApplication.class, args);
    }
}
