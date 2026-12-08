package units;

import java.util.List;

import game.MovesSuper;
import game.UnitSuper;
import moves.*;

public class Pyromancer extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Pyromancer(int id) {
		List<MovesSuper> move = List.of(new Blaze(0),new CinderToss(1),new HyperBlaze(2));
	    super(id, "Pyromancer", 0, 100, 175, 75, 100, 25, 3, move);
	}
}