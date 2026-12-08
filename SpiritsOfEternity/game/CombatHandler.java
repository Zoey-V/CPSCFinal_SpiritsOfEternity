package game;

import java.util.List;

import units.*;
import moves.Struggle;


import java.util.Arrays;

public class CombatHandler {
	public static void main(String[] args) {
		
	}
	//temporary/MVP static hardcoded enemy team (game is currently a single battle... sigh...
	private static List<Unit> Team = Arrays.asList(new Unit(new Witchblade(0), false),new Unit(new Witch(1), false),new Unit(new Dryad(2), false),new Unit(new Witchborn(3), false));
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
	
	public static boolean teamAlive() {
		
		for(Unit unit:Team) {
			if(unit == null) continue;
			if(unit.isAlive()) return true;
		}
		return false;
	}
	
	public static void takeTurn() {
		Unit unit = enemyUnit;
		UnitSuper unitType = enemyUnit.getUnitType();
		int physPowerSup = unitType.getPhysicalPower();
		int spiritPowerSup = unitType.getSpiritPower();
		int spiritPower;
		int physPower;
		boolean effectiveType = true;
		//true = phys false = spirit
		
		
		//process in order: determines total damage multiplier agaisnt player unit for phys or spirit moves
		//then, for each move, sees if total damage would exceed the greatest found so far
		//starting at first known. Then, it uses the most damaging move found.
		if(physPowerSup<=50) {
			physPower = (int) (physPowerSup*((Math.round(physPowerSup/100))));
    	}else if(physPowerSup>50 && physPowerSup<200) {
    		physPower = (int) ((1+(0.5*(Math.log(physPowerSup/50)/Math.log(2)))));
    	}else{
    		physPower = (int) ((physPowerSup/100));
    	}
		
		if(spiritPowerSup<=50) {
			spiritPower = (int) (spiritPowerSup*((Math.round(spiritPowerSup/100))));
    	}else if(spiritPowerSup>50 && spiritPowerSup<200) {
    		spiritPower = (int) ((1+(0.5*(Math.log(spiritPowerSup/50)/Math.log(2)))));
    	}else{
    		spiritPower = (int) ((spiritPowerSup/100));
    	}
		
		
		int physDefSup = Player.getActiveUnit().getUnitType().getDefencePhys();
		int spiritDefSup = Player.getActiveUnit().getUnitType().getDefenceSpirit();
		double physDef = ((1-(physDefSup/(physDefSup+150))));
		double spiritDef = ((1-(spiritDefSup/(spiritDefSup+150))));
		
		int physMult = (int) (physDef * physPower);
		int spiritMult = (int) (spiritDef * spiritPower);
		
		//known logic issue: if all moves are worse than struggle, it will use it instead.
		//meant to only be used due to no stamina.
		//Should be impossible due to move powers, so considered non-issue. May change with addition of certain combination status moves.
		//secondary issue: Healing Sap will be used improperly. Considered less important than shipping Minimum Viable Product, but next in line of importance.
		Moves effectiveMove = new Moves(new Struggle(0));
		for(Moves move : unit.getMoves()) {
			if(move == null) continue;
			if (move.getStamina() <= 0) continue;
			if(move.getMove().isPhysical()) {
				if((move.getMove().getPower() * physMult) > effectiveMove.getMove().getPower() * physMult) {
					effectiveMove = move;
				}
			}else {
				if((move.getMove().getPower() * spiritMult) > effectiveMove.getMove().getPower() * spiritMult) {
					effectiveMove = move;
				}
			}
		}
		
		//adds most effective move to queue
		EventHandler.addEvent(new CombatEvent(effectiveMove.getMove(),enemyUnit.getUnitType().getSpeed(),enemyUnit,Player.getActiveUnit()));
		effectiveMove.useStamina();
		EventHandler.handleCombat();
	}
}


