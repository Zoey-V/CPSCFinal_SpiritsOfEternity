package game;

public class CombatEvent {
	Moves move;
	int speed;
	Unit user;
	Unit target;
	
	public CombatEvent(Moves move, int speed, Unit user, Unit target) {
		this.move = move;
		this.speed = speed;
		this.user = user;
		this.target = target;
	}
	
	
	public Moves getMove() {return move;}
	public int getSpeed() {return speed;}
	public Unit getUser() {return user;}
	public Unit getTarget() {return target;}
}
