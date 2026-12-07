package units;

import java.util.List;

import game.Moves;
import game.UnitSuper;
import moves.*;

public class Witchborn extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Witchborn(int id) {
		List<Moves> move = List.of(new Moves(new BlightSunder(0)),new Moves(new MalformedFist(1)),new Moves(new Smash(0)));
	    super(id, "Witchborn", 7, 450, 40, 180, 100, 180, 3, move);
	}
} 