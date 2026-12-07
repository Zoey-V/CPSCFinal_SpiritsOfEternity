package moves;

import game.MovesSuper;
import game.Unit;

public class HealingSap extends MovesSuper {
	//ID, Name, ElementID, Power, ACC, Stam, IsPhys?
	public HealingSap(int id) {
	    super(id, "Healing Sap", 6, 160, 100, 5, false);
	}
	
	//need to define a target in parameters, so... for now, it autotargets the self regardless.
	//in the future, I can implement targeting modes per move type, when/if multi-unit battles exist (e.g. duos, trios, 1vSwarm)
	@Override 
	public void execute(Unit user, Unit target) {
		user.Heal(super.getPower() * user.getUnitType().getSpiritPower());
	}
	
}