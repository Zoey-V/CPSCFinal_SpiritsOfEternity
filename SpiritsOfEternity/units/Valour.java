package units;

import java.util.List;

import game.MovesSuper;
import game.UnitSuper;
import moves.*;

public class Valour extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense, speed
	public Valour(int id) {
		List<MovesSuper> move = List.of(new Smash(0),new LuckNPluck(1));
	    super(id, "Shard of Valour", 12, 180, 20, 200, 0, 150, 3,move);
	}
} 