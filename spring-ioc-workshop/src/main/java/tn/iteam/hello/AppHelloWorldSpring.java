package tn.iteam.hello;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//Classe Principale
public class AppHelloWorldSpring {
    public static void main(String[] args) {
        //1. Create a spring Context
        AnnotationConfigApplicationContext context
                = new AnnotationConfigApplicationContext(HelloWorldConfiguration.class);
        //2. Rechercher notre Bean
        System.out.println(context.getBean("name"));
    }
}
