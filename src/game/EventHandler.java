//Zoey.Oldham
//11/25/2026
//handles combat, damage, ability triggers, similar events, etc

package game;


public class EventHandler {
    public static void main(String[] args) {
    /*
     //Cases, in index order: 
    	switch(moveData[0]) {
    		case 0:
    			break;
    		case 1:
    			dealDamageTarget(moveData[1],moveData[2],moveData[3],User,Target,moveData[4])
    			break;
    		case 2:
    		case 3:
    		case 4:
    		default:
    			System.out.println("Unknown event ID failed to occur!");
    	}
    */
    }
    public static void dealDamage(int power, int element, int type, ObjectName user, ObjectName target, boolean retaliate) {
    	//type: phys or spirit, for pwr/def stats
    	//Element: Martial, Magic, Artillery, Holy, or -1 for 'null'/typeless damage
    	//Power is base power, and effected by typal power of user. Neither base nor stat power ever exceed 250.
    	/*
    	if(power<0){
    	//move is a healing move, do not resist
    	//healing always uses spirit power
    	target.heal(power*(user.getSpiritPowerMult));
    	}
    	 
    	power+=?
    	if(user.getType = element){
    		power *= 1.2;
    	}
    	if(target.getType = typeChart[element][0]){
    		power *= typeChart[element][1];
    	}
    	if(target.IsVulnerable
    	target.damage(power)
    	 */
    	
    	
    	/*
    	if(retaliation = true){
    		if(target.HasRetaliation){
    			if(target.getRetaliationDamage != null && target.getRetaliationDamage[0]>0){
    				dealDamageTarget(target.getRetaliationPower,?,?,target,user,false);
    			}
    			if(target.RetaliationStatus != null && target.RetaliationStatus[0] > 0){
    				dealStatusTarget(?);
    			}
    		}
    	}
    	*/
    }
	public static void dealDamageAOEEnemy(int power, int element, int type, ObjectName user, ObjectName target, boolean retaliate) {
		
	}
    public static void dealStatusTarget(int potency, int statusID, int statusType, ObjectName user, ObjectName target) {
    	//chance: chance to deal status, statusID: ID# of dealt status, potency: potency of dealt status
    	//if(rng < chance){
    	//	Status objectName = new Status();
    	//}
    }
}