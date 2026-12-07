package game;

import java.util.List;

import units.*;


import java.util.Arrays;

public class CombatHandler {
	public static void main(String[] args) {
		
	}
	//temporary/MVP static hardcoded enemy team (game is currently a single battle... sigh...
	private static List<Unit> Team = Arrays.asList(new Unit(new Witchblade(0), false),new Unit(new Witch(1), false),new Unit(new Pyrovore(2), false),new Unit(new Witchborn(3), false));
	private static Unit enemyUnit = Team.get(0);
	
	public static Unit getEnemyUnit() {return enemyUnit;}
	public static Unit getEnemyUnitAtIndex(int index) {return Team.get(index);}
	public static List<Unit> getEnemyTeam() {return Team;}
	public static void swapActiveUnit(int index) {enemyUnit = Team.get(index);}
	public static String teamString() {
    	String text = "";
    	for(Unit index :Team) {
    		UnitSuper unit = index.getUnitType(); 
    		text.concat(unit.getName() +"("+ index.getHealth() +"/"+ unit.getHealthMax() +"), ");
    	}
    	return text;
    }
}
