package tn.iteam.game;

/**
 * Couplage Faible:  Fermé a la modification
 */
public class GameRunner {

    private GameConsole game;

    public GameRunner(GameConsole game) {
        this.game = game;
    }
    // Excecution du jeu
    public void run(){
        System.out.println("Running game: "+game.getClass().getSimpleName());
        game.up();
        game.down();
        game.left();
        game.right();
    }
}
