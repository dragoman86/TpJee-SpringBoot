package tn.iteam;

import tn.iteam.game.GameRunner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("tn.iteam.game")
public class AppGaming025spring {
    public static void main(String[] args){
        AnnotationConfigApplicationContext context =new AnnotationConfigApplicationContext(AppGaming025spring.class);
        context.getBean(GameRunner.class).run();
    }
}
