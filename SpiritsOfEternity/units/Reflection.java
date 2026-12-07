package units;

import java.util.List;

import game.Moves;
import game.UnitSuper;
import moves.*;

public class Reflection extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Reflection(int id) {
		List<Moves> move = List.of(new Moves(new Echo(0)));
	    super(id, "???", 0, 50, 250, 0, 250, 250, 4,move);
	}
	//Boss entity, only has one move with 5 stam and dies after using them all
	//Jumpscare slash 'full team alive' check slash easy win if you can break it early
}