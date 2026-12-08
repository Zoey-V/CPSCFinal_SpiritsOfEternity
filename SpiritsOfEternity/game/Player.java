//


package game;
import units.*;

import java.util.List;
import java.util.Arrays;

public class Player {
	//temporary fixed starting team
    //IDs are dummy values because IDS are currently defunct, and if I can fix that I wont need to do this regardless
    
	static List<Unit> Team = Arrays.asList(new Unit(new Pyromancer(0), true),new Unit(new Hamadryad(1), true),new Unit(new Lithoform(2), true),new Unit(new Valour(3), true));
    //For when I make this properly flexible
    //List<Unit> Team = Arrays.asList(new Unit[5]);
    //Team.set(xyz)
    static Unit ActiveUnit = Team.get(0);

    public static Unit getActiveUnit() {return ActiveUnit;}
    public static int getActiveUnitIndex() {return Team.indexOf(ActiveUnit);}
    public static Unit getTeamIndex(int index) {return Team.get(index);}
    public static List<Unit> getTeam() {return Team;}
    
    public static boolean teamAlive() {	
		for(Unit unit:Team) {
			if(unit == null) continue;
			if(unit.isAlive()) return true;
		}
		return false;
	}
    
    
    public static void swapActiveUnit(int index) {ActiveUnit = Team.get(index);}
    public static String teamString() {
    	String text = "";
    	for(Unit index :Team) {
    		if(index == null) {
    			continue;
    		}
    		UnitSuper unit = index.getUnitType(); 
    		text.concat(unit.getName() +" ("+ index.getHealth() +"/"+ unit.getHealthMax() +"), ");
    	}
    	return text;
    }
   

}