package units;

import java.util.List;

import game.Moves;
import game.UnitSuper;
import moves.*;

public class Lithoform extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Lithoform(int id) {
		List<Moves> move = List.of(new Moves(new PaleoSlam(0)),new Moves(new Smash(0)));
	    super(id, "Lithoform", 2, 350, 0, 175, 0, 200, 1, move);
	}
}