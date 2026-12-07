package moves;

import game.MovesSuper;

public class Smash extends MovesSuper {
	//ID, Name, ElementID, Power, ACC, Stam, IsPhys?
	public Smash(int id) {
	    super(id, "Smash", 0, 125, 95, 20, true);
	}
}