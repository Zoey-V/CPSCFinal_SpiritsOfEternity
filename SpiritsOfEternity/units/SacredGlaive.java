package units;

import java.util.List;

import game.Moves;
import game.UnitSuper;
import moves.*;

public class SacredGlaive extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense, speed
	public SacredGlaive(int id) {
		List<Moves> move = List.of(new Moves(new LuckNPluck(0)));
	    super(id, "Sacred Ensouled Weapon", 12, 80, 20, 200, 50, 50, 4, move);
	}
} 