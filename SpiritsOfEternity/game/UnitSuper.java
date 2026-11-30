package game;

public abstract class UnitSuper {
	private int powerSpirit = 49;
	private int powerPhys = 51;
	private int healthMax = 777777;
	private int defenceSpirit = 1000001;
	private int defencePhys = 999999; 
	private int element = 0;
	private String name = "bunny"; 
	private int ID;
	//Default case is the Immortal But Improbably Strong Bnnuy <3
	//if this shows up in normal play due to invalid constructors may god save you
	//and me trying to patch it

	public UnitSuper(int ID, String name, int element, int healthMax, int powerSpirit, int powerPhys, int defenceSpirit, int defencePhys) {
		this.name = name;
		this.ID = ID;
		this.element = element;
		if(ID!=-1) {
			this.powerSpirit = powerSpirit;
			this.powerPhys = powerPhys;
			this.defenceSpirit = defenceSpirit; 
			this.defencePhys = defencePhys;
			this.healthMax = healthMax;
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
	public int getDefenceSpirit() {return defenceSpirit;}
	public int getDefencePhys() {return defencePhys;}
	public int getSpiritPower() { return powerSpirit; }
	public int getPhysicalPower() { return powerPhys; }
}
