package moves;

import game.GameGUI;
import game.MovesSuper;
import game.Unit;

public class HealingSap extends MovesSuper {
	//ID, Name, ElementID, Power, ACC, Stam, IsPhys?
	public HealingSap(int id) {
	    super(id, "Healing Sap", 6, 60, 100, 5, false);
	}
	
	//need to define a target in parameters, so... for now, it autotargets the self regardless.
	//in the future, I can implement targeting modes per move type, when/if multi-unit battles exist (e.g. duos, trios, 1vSwarm)
	@Override 
	public void execute(Unit user, Unit target) {
		int result;
		int userPower = user.getUnitType().getSpiritPower();
		if(userPower<=50) {
    		result = (int) (super.getPower()*(0.5+(Math.round(userPower/100))));
    	}else if(userPower>50 && userPower<200) {
    		result = (int) (super.getPower()*(1+(Math.log(userPower/50)/Math.log(2))));
    	}else{
    		result = (int) (super.getPower()*(userPower/100));
    	}
		
		user.Heal(result);
		GameGUI.updateCombatLog(user.getUnitType().getName() + " healed " + result + " health!");
	}
	
}