//Zoey.Oldham
//11/25/2026
//handles combat, damage, ability triggers, similar events, etc

package game;

import java.util.ArrayList;
public class EventHandler {
	private static ArrayList<CombatEvent> queue;
	
    public static void main(String[] args) {
    	
    }
    
    public static void handleQueue(ArrayList<CombatEvent> events) {
    	//creates and handles event queues in combat <3
    	events.sort((a, b) -> Integer.compare( b.getSpeed(), a.getSpeed()));
    	
    	
    	for(CombatEvent turn : events) {
    		turn.getMove().execute(turn.getUser(), turn.getTarget());
    		//yayworlD <3
    		GameGUI.updateCombatLog(turn.getUser().getUnitType().getName() + " used " + turn.getMove().getName() + " on " + turn.getTarget().getUnitType().getName()+ "!");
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