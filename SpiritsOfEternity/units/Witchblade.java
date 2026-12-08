package units;

import java.util.List;

import game.MovesSuper;
import game.UnitSuper;
import moves.*;

public class Witchblade extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Witchblade(int id) {
		List<MovesSuper> move = List.of(new BlightBlade(0),new Envenom(1));
	    super(id, "Witchblade", 7, 200, 120, 140, 140, 150, 4, move);
	}
} 