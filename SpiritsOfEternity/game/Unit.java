package game;

import java.util.List;
import java.util.Arrays;
import units.*;
import moves.*;

public class Unit  {
	UnitSuper unitType;
	int health;
	List<Moves> movelist = Arrays.asList(null,null,null,null);
	List<MovesSuper> learnable; 
	boolean allegiance;
	
	public Unit(UnitSuper bunny, boolean isFriendly) {
		this.unitType = bunny; //because every unit is legally a type of bunny in-lore. Not even joking anymore that's canon as of now.
		this.health = unitType.getHealthMax();
		int index = 0;
		for(MovesSuper move : unitType.getMoves()) {
			if(move == null) continue;
			this.movelist.set(index, new Moves(move));
			index++;
		}
		this.allegiance = isFriendly;
    }
	
	public void dealDamage(int damage) {
		this.health -= Math.abs(damage);
		if(this.health < 0) {
			this.health = 0;
		}
	}
	public void Heal(int healing) {
		this.health += Math.abs(healing);
		if(this.health > unitType.getHealthMax()) {
			this.health = unitType.getHealthMax();
		}
	} 
	public void resetHealth() {this.health = unitType.getHealthMax();} 
	public UnitSuper getUnitType() {return this.unitType;}
	public int getHealth() {return this.health;}
	public boolean isAlive() {if(this.health>0) {return true;} else {return false;}}
	public boolean isFriendly() {return allegiance;}
	public Moves getMoveIndex(int index) { return movelist.get(index); }
	public List<Moves> getMoves() { return movelist; }
}