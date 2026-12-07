package units;

import java.util.List;

import game.Moves;
import game.UnitSuper;
import moves.*;

public class Valour extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense, speed
	public Valour(int id) {
		List<Moves> move = List.of(new Moves(new Smash(0)),new Moves(new LuckNPluck(1)));
	    super(id, "Shard of Valour", 12, 80, 20, 200, 50, 50, 3,move);
	}
} 