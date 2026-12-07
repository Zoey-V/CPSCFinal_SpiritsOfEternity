package units;

import java.util.List;

import game.Moves;
import game.UnitSuper;
import moves.*;

public class Pyrovore extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Pyrovore(int id) {
		List<Moves> move = List.of(new Moves(new CinderMissiles(0)),new Moves(new Blaze(1)));
	    super(id, "Pyrovore", 3, 180, 200, 0, 180, 50, 4, move);
	}
}