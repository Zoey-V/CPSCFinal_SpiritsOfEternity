package game;

import java.util.List;
import units.*;
import moves.*;

public class Unit  {
	UnitSuper unitType;
	int health;
	List<Moves> movelist;
	List<MovesSuper> learnable; //unusued w/o level system
	
	public Unit(UnitSuper bunny) {
		this.unitType = bunny; //because every unit is legally a type of bunny in-lore. Not even joking anymore that's canon as of now.
		this.health = unitType.getHealthMax();
		
		//temporarily have movelists hardcoded, until better system in place. Minimum Viable Product first
		int index = 0;
		for(Moves move : this.unitType.getMoves()) {
			this.movelist.set(0, move);
			index++;
		}
    }
	
	public void dealDamage(int damage) {this.health -= Math.abs(damage);}
	public void Heal(int healing) {this.health += Math.abs(healing);} 
	public UnitSuper getUnitType() {return this.unitType;}
	public int getHealth() {return this.health;}
	public boolean isAlive() {if(this.health>0) {return true;} else {return false;}}
}