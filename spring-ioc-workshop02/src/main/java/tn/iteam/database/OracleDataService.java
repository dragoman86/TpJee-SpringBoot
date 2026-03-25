package tn.iteam.database;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class OracleDataService implements DataService{
    public int[] retrieveData() {
        return new int[] { 100, 220, 350, 420, 5547 };
    }
}
