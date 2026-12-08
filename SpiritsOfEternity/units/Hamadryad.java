package units;

import game.UnitSuper;
import moves.*;
import game.MovesSuper;
import java.util.List;

public class Hamadryad extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Hamadryad(int id) {
		List<MovesSuper> move = List.of(new SporeCloud(0), new RootSlam(1),new HealingSap(2));
	    super(id, "Hamadryad", 6, 420, 140, 85, 125, 140, 2,move);
	}
} 