package units;

import java.util.List;

import game.MovesSuper;
import game.UnitSuper;
import moves.*;

public class Spiderling1 extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Spiderling1(int id) {
		List<MovesSuper> move = List.of(new Envenom(0));
	    super(id, "Young Death Spider", 7, 50, 0, 40, 60, 0, 6, move);
	}
} 