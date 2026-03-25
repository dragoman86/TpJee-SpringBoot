package tn.iteam.game.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tn.iteam.game.GameConsole;
import tn.iteam.game.GameRunner;
import tn.iteam.game.MarioGame;

@Configuration
public class GamingConfiguration {
    public GameConsole game() {
        var game = new MarioGame();
        return game;
    }
    @Bean
    public GameRunner gameRunner(GameConsole game){
        return new GameRunner(game);
    }
}
