package game;

import java.util.List;
import java.util.Arrays;

public abstract class UnitSuper {
	private int powerSpirit = 49;
	private int powerPhys = 51;
	private int healthMax = 777777;
	private int defenceSpirit = 1000001;
	private int defencePhys = 999999; 
	private int element = 0;
	private int speed = 7;
	private String name = "bunny"; 
	private int ID;
	private List<Moves> movelist = Arrays.asList(null,null,null,null); 
	//only learnables were intended for the Super but Minimum Viable Product comes first
	
	//Default case is the Immortal But Improbably Weak Bnnuy <3
	//if this shows up in normal play due to invalid constructors may god save you
	//and me trying to patch it
	
	//if add move learning, add List<MovesSuper> learn to parameters
	public UnitSuper(int ID, String name, int element, int healthMax, int powerSpirit, int powerPhys, int defenceSpirit, int defencePhys, int speed, List<Moves> moves) {
		this.name = name;
		this.ID = ID;
		//ID currently does not matter, WILL matter if I can get csv indexing up for unit loading
		//unit stats are hardcoded anyways so... classes work for now.
		
		//horrible solution to this to get min via prod
		this.movelist = moves; 
		int index=0;
		for(Moves move : moves) {
			this.movelist.set(index, move);
			index++;
		}
		
		if(ID!=-1) {
			this.powerSpirit = powerSpirit;
			this.powerPhys = powerPhys;
			this.defenceSpirit = defenceSpirit; 
			this.defencePhys = defencePhys;
			this.healthMax = healthMax;
			this.speed = speed;
			//this.LearnableMoves = learn
		}
		//if ID = -1 use default, for Bunny secret later :D :D :D
    }
	
	public void damage(int damage, boolean isPhysical, Unit unit){
		int result;
		int defence = isPhysical ? this.defencePhys : this.defenceSpirit;
		
		result = (int) (damage*(1-(defence/(defence+150))));
		
		unit.dealDamage(result);
	}

	
	public String getName() {return name;}
	public int getHealthMax() {return healthMax;}
	public int getSpeed() {return speed;}
	public int getDefenceSpirit() {return defenceSpirit;}
	public int getDefencePhys() {return defencePhys;}
	public int getSpiritPower() { return powerSpirit; }
	public int getPhysicalPower() { return powerPhys; }
	
	public List<Moves> getMoves() { return movelist; }
}
