//


package game;
import units.*;

import java.util.List;
import java.util.Arrays;

public class Player {
    public static void main(String[] args) {
    	
    }
    public static void turn() {
    	
    }
    //temporary fixed starting team
    //IDs are dummy values because IDS are currently defunct, and if I can fix that I wont need to do this regardless
    List<Unit> Team = Arrays.asList(new Unit(new Pyromancer(0)),new Unit(new Hamadryad(1)),new Unit(new Lithoform(2)),null,null,null);
    //For when I make this properly flexible
    //List<Unit> Team = Arrays.asList(new Unit[5]);
    //Team.set()
    
    Unit ActiveUnit = Team.get(0);

}