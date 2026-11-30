//Zoey.Oldham
//11/25/2026
//handles combat, damage, ability triggers, similar events, etc

package game;


import java.util.ArrayList;
import java.util.List;
public class EventHandler {
    public static void main(String[] args) {
    	
    }
    
    public static void handleCombat(ArrayList<CombatEvent> events) {
    	//creates and handles event queues in combat <3
    	events.sort((a, b) -> Integer.compare( b.getSpeed(), a.getSpeed()));
    	
    	
    	for(CombatEvent turn : events) {
    		turn.getMove().Execute(turn.getUser(), turn.getTarget());
    		//yayworlD <3
    	}
    }
}