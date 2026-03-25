package tn.iteam.database;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import tn.iteam.game.GameRunner;

@Configuration
@ComponentScan("tn.iteam.database")
public class AppMainDataBase {
    public static void main(String[] args){
        AnnotationConfigApplicationContext context =new AnnotationConfigApplicationContext(tn.iteam.database.AppMainDataBase.class);
        BusinessCalculationService Service = context.getBean(BusinessCalculationService.class);
                System.out.println("Le Max est : " + Service.findMax());
    }
}
