package tn.iteam.game.spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import tn.iteam.game.GameConsole;
import tn.iteam.game.GameRunner;
import tn.iteam.hello.HelloWorldConfiguration;

public class AppGamingSpring {
    public static void main(String[] args) {
        //Create Context
        AnnotationConfigApplicationContext context
                = new AnnotationConfigApplicationContext(GamingConfiguration.class);
        //2. Run the Game
        GameRunner gameRunner = context.getBean(GameRunner.class);
        gameRunner.run();
    }
}
