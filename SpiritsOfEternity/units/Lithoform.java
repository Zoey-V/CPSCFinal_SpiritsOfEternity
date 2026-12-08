package units;

import java.util.List;

import game.MovesSuper;
import game.UnitSuper;
import moves.*;

public class Lithoform extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Lithoform(int id) {
		List<MovesSuper> move = List.of(new PaleoSlam(0),new Smash(0));
	    super(id, "Lithoform", 2, 350, 0, 175, 0, 200, 1, move);
	}
}