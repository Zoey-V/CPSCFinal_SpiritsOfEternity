package units;

import java.util.List;

import game.MovesSuper;
import game.UnitSuper;
import moves.*;

public class Dryad extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Dryad(int id) {
		List<MovesSuper> move = List.of(new SporeCloud(0), new RootSlam(1),new HealingSap(2));
	    super(id, "Dryad", 6, 425, 160, 85, 150, 125, 2, move);
	}
} 