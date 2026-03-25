package tn.iteam.hello;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//1.classe de configuration:
@Configuration
public class HelloWorldConfiguration {
    @Bean
    public String name(){
        return "Walid";
    }
}
