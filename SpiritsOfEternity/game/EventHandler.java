//Zoey.Oldham
//11/25/2026
//handles combat, damage, ability triggers, similar events, etc

package game;

import java.util.List;
import java.util.ArrayList;

public class EventHandler {
	private static List<CombatEvent> queue = new ArrayList<>();
	
    public static void main(String[] args) {
    	
    }
    
    public static void handleQueue(List<CombatEvent> events) {
    	//creates and handles event queues in combat <3
    	events.sort((a, b) -> Integer.compare( b.getSpeed(), a.getSpeed()));
    	
    	
    	for(CombatEvent turn : events) {
    		if(turn.getUser().isAlive()) {
    			turn.getMove().execute(turn.getUser(), turn.getTarget());
        		//yayworlD <3
        		GameGUI.updateCombatLog(turn.getUser().getUnitType().getName() + " used " + turn.getMove().getName() + " on " + turn.getTarget().getUnitType().getName()+ "!");
    		}
    	}
    }
    
    public static void handleCombat() {
    	handleQueue(queue);
    	queue.clear();
    }
    
    public static void addEvent(CombatEvent event) {
    	queue.add(event);
    }
}