package game;

public class CombatEvent {
	MovesSuper move;
	int speed;
	Unit user;
	Unit target;
	
	public CombatEvent(MovesSuper move, int speed, Unit user, Unit target) {
		this.move = move;
		this.speed = speed;
		this.user = user;
		this.target = target;
	}
	
	
	public MovesSuper getMove() {return move;}
	public int getSpeed() {return speed;}
	public Unit getUser() {return user;}
	public Unit getTarget() {return target;}
}
