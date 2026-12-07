package units;

import java.util.List;

import game.Moves;
import game.UnitSuper;
import moves.*;

public class Bunny extends UnitSuper {
	//ID, Name, ElementID, maxhp, spirit power, phys power, spirit defense, phys defense
	public Bunny() {
		List<Moves> move = List.of(new Moves(new Struggle(0)),new Moves(new Smash(1)));
	    super(-1, "Bunny*Bunny*Bunny", 67, 777777, 777, 777, 777, 777, 7, move);
	}
	//Default unit def, JUST in case
	
	//In full version, I could give one unit a super stupid "lower defence by a lot + charge 2-3 turns" move to do subsitute move
	//but it sends you back to team and summons a temporary "Bunny" unit to win Mahoraga style :3 (it knows 2 moves and one is snuggles (status charm contact move))
	// ^ legitimate planning & notes ^
} 
