package game;

public class Unit  {
	UnitSuper unitType;
	int health;
	
	public Unit(UnitSuper bunny) {
		this.unitType = bunny; //because every unit is legally a type of bunny in-lore. Not even joking anymore that's canon as of now.
		this.health = unitType.getHealthMax();
    }
	
	public void dealDamage(int damage) {this.health -= Math.abs(damage);}
	public void Heal(int healing) {this.health += Math.abs(healing);} 
	public UnitSuper getUnitType() {return this.unitType;}
}