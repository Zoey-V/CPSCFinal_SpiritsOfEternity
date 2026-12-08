package game;

import java.util.Random;
public abstract class MovesSuper {
	private String name;
    private int power;
    private int accuracy;
    private int maxStamina;
    private boolean isPhysical;
    private int ID;
    private int element;
    
    public MovesSuper(int ID, String name, int element, int power, int accuracy, int stamina, boolean moveType) {
    	this.ID = ID;
    	this.element = element;
    	this.isPhysical = moveType;
    	this.name = name;
        this.power = power;
        this.accuracy = accuracy;
        this.maxStamina = stamina;
    }
    public void execute(Unit user, Unit target){
    	int result;
    	int userPower = isPhysical ? user.getUnitType().getPhysicalPower() : user.getUnitType().getSpiritPower();
    	userPower -= 30;
    	if(userPower < 0) {
    		userPower = 0;
    	}
    	//check move type, assign power as needed
    	
    	//accuracy check
    	Random rand = new Random();
    	if((rand.nextInt(99)+1) <= accuracy) {
    		//damage calcs. under 50 is detrimental, between 50-200 is non-linear positive scaling, past 200 resumes initial linear scaling.
        	if(userPower<=50) {
        		result = (int) (power*(0.5+(Math.round(userPower/100))));
        	}else if(userPower>50 && userPower<200) {
        		result = (int) (power*(1+(0.5*(Math.log(userPower/50)/Math.log(2)))));
        	}else{
        		result = (int) (power*(userPower/100));
        	}
        	//does 20% more or less damage at random, 5% chance at either
        	int crit = rand.nextInt(20);
        	if(crit==19) {
        		result *= 1.2;
        	}else if(crit == 0) {
        		result *= 0.8;
        	}
        	//Check weaknesses here if I add it
        	
        	//deals final damage, move typed properly
        	target.getUnitType().damage(result, isPhysical, target);
        	GameGUI.updateCombatLog(target.getUnitType().getName() + " took " + result + " damage!");
        	if(target.getHealth() <= 0) {
        		if(target.allegiance) {
        			for(Unit unit:Player.getTeam()) {
        				if(unit == null) continue;
        				if(unit.isAlive()) {
        					Player.swapActiveUnit(Player.getTeam().indexOf(unit));
        					break;
        				}
        				if(!Player.teamAlive()) {
        					GameGUI.Lose();
        				}
        			}
        		}else {
        			for(Unit unit:CombatHandler.getEnemyTeam()) {
        				if(unit == null) continue;
        				if(unit.isAlive()) {
        					CombatHandler.swapActiveUnit(CombatHandler.getEnemyTeam().indexOf(unit));
        					break;
        				}
        			}
        			if(!CombatHandler.teamAlive()) {
    					GameGUI.Win();
    				}
        		}
        		
        		GameGUI.updateCombatLog(target.getUnitType().getName() + " perished!!");
        	}
    	}
    }

    // Getters
    public String getName() { return name; }
    public int getPower() { return power; }
    public int getAccuracy() { return accuracy; }
    public int getStamina() { return maxStamina; }
    public boolean isPhysical() {return isPhysical;}
}