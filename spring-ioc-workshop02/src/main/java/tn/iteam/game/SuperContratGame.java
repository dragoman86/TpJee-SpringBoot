package tn.iteam.game;
import org.springframework.stereotype.Component;

@Component
public class SuperContratGame implements GameConsole{
    @Override
    public void up(){
        System.out.println("Jump ya si Contrat");
    }
    @Override
    public void down(){
        System.out.println("Go into a hole");
    }
    @Override
    public void left(){
        System.out.println("Go back");
    }
    @Override
    public void right(){
        System.out.println("Accelerate");
    }
}

