package units;

import java.util.List;

import game.Moves;
import game.UnitSuper;
import moves.*;

public class Witch extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Witch(int id) {
		List<Moves> move = List.of(new Moves(new BlightSunder(0)),new Moves(new Blight(1)));
	    super(id, "Witch of the Bloom", 7, 125, 180, 55, 155, 85, 3, move);
	}
} 