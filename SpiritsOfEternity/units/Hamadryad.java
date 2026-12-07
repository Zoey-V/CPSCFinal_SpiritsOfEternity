package units;

import game.UnitSuper;
import moves.*;
import game.Moves;
import java.util.List;

public class Hamadryad extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Hamadryad(int id) {
		List<Moves> move = List.of(new Moves(new SporeCloud(0)), new Moves(new RootSlam(1)),new Moves(new HealingSap(2)));
	    super(id, "Hamadryad", 6, 420, 140, 85, 125, 140, 2,move);
	}
} 