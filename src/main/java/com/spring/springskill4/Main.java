package com.spring.springskill4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation
              .AnnotationConfigApplicationContext;
import org.springframework.context.support
              .ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        // ── PART A: XML Configuration ──────────────────
        System.out.println("===== XML CONFIGURATION =====");

        ApplicationContext xmlContext =
            new ClassPathXmlApplicationContext(
                "applicationContext.xml");

        // Constructor Injection
        Student s1 = (Student) xmlContext
                        .getBean("studentConstructor");
        System.out.println("\n✅ Constructor Injection:");
        System.out.println(s1);

        // Setter Injection
        Student s2 = (Student) xmlContext
                        .getBean("studentSetter");
        System.out.println("\n✅ Setter Injection:");
        System.out.println(s2);

        ((ClassPathXmlApplicationContext) xmlContext).close();

        // ── PART B: Annotation Configuration ───────────
        System.out.println(
            "\n===== ANNOTATION CONFIGURATION =====");

        AnnotationConfigApplicationContext annoContext =
            new AnnotationConfigApplicationContext(
                AppConfig.class);

        StudentAnnotation s3 = annoContext
            .getBean("studentAnnotation", 
                      StudentAnnotation.class);
        System.out.println("\n✅ Annotation Injection:");
        System.out.println(s3);

        annoContext.close();
    }
}
