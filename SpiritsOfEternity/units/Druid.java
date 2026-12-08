package units;

import java.util.List;

import game.MovesSuper;
import game.UnitSuper;
import moves.*;

public class Druid extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Druid(int id) {
		List<MovesSuper> move = List.of(new SporeCloud(0), new RootSlam(1),new Smash(2));
	    super(id, "Druid", 6, 125, 40, 85, 100, 25, 3, move);
	}
} 