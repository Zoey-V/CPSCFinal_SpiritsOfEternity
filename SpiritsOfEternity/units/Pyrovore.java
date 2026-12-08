package units;

import java.util.List;

import game.MovesSuper;
import game.UnitSuper;
import moves.*;

public class Pyrovore extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Pyrovore(int id) {
		List<MovesSuper> move = List.of(new CinderMissiles(0),new Blaze(1));
	    super(id, "Pyrovore", 3, 180, 200, 0, 180, 50, 4, move);
	}
}