package tn.iteam.game;

import tn.iteam.game.GameRunner;
import tn.iteam.game.MarioGame;

public class AppGamingTightCoupling {

    public static void main(String[] args) {

        // Création du jeu avec new (couplage faible)
        GameConsole game;
        game = new MarioGame();

        // Injection de dépendance
        var gameRunner = new GameRunner(game);

        // Exécution du jeu
        gameRunner.run();
    }
}
