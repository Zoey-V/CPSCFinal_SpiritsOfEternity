package moves;

import game.MovesSuper;

public class CinderMissiles extends MovesSuper {
	//ID, Name, ElementID, Power, ACC, Stam, IsPhys?
	public CinderMissiles(int id) {
	    super(id, "Cinder Missiles", 3, 85, 200, 25, false);
	    //200 acc should just mean that, if I add acc reducers later, this move still hits
	}
} 