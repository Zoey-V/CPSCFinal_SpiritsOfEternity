package units;

import java.util.List;

import game.Moves;
import game.UnitSuper;
import moves.*;

public class Pyromancer extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Pyromancer(int id) {
		List<Moves> move = List.of(new Moves(new Blaze(0)),new Moves(new CinderToss(1)),new Moves(new HyperBlaze(2)));
	    super(id, "Pyromancer", 0, 100, 175, 75, 100, 25, 3, move);
	}
}