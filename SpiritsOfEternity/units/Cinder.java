package units;

import java.util.List;

import game.MovesSuper;
import game.UnitSuper;
import moves.*;

public class Cinder extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Cinder(int id) {
		List<MovesSuper> move = List.of(new CinderToss(0));
	    super(id, "Cinder", 3, 80, 120, 0, 100, 0, 5, move);
	}
}