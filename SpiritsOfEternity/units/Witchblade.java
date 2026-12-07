package units;

import java.util.List;

import game.Moves;
import game.UnitSuper;
import moves.*;

public class Witchblade extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Witchblade(int id) {
		List<Moves> move = List.of(new Moves(new BlightBlade(0)),new Moves(new Envenom(1)));
	    super(id, "Witchblade", 7, 200, 120, 140, 140, 150, 4, move);
	}
} 