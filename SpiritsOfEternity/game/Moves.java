package game;

public abstract class Moves {
	private String name;
    private int power;
    private int accuracy;
    private int maxStamina;
    private boolean isPhysical;
    private int ID;
    private int element;
    
    public Moves(int ID, String name, int power, int accuracy, int stamina, int element, boolean moveType) {
    	this.ID = ID;
    	this.element = element;
    	this.isPhysical = moveType;
    	this.name = name;
        this.power = power;
        this.accuracy = accuracy;
        this.maxStamina = stamina;
    }
    public void Execute(Unit user, Unit target){
    	int result;
    	int userPower = isPhysical ? user.getUnitType().getPhysicalPower() : user.getUnitType().getSpiritPower();
    	//check move type, assign power as needed
    	
    	//damage calcs. under 50 is detrimental, between 50-200 is non-linear positive scaling, past 200 resumes initial linear scaling.
    	if(userPower<=50) {
    		result = (int) (power*(0.5+(Math.round(userPower/100))));
    	}else if(userPower>50 && userPower<200) {
    		result = (int) (power*(1+(Math.log(userPower/50)/Math.log(2))));
    	}else{
    		result = (int) (power*(userPower/100));
    	}
    	
    	//deals final damage, move typed properly
    	target.getUnitType().damage(result, isPhysical, target);
    }

    // Getters
    public String getName() { return name; }
    public int getPower() { return power; }
    public int getAccuracy() { return accuracy; }
    public int getStamina() { return maxStamina; }
}