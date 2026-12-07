package game;

public class Moves  {
	MovesSuper move;
	private int stamina;
	
	public Moves(MovesSuper move) {
		this.move = move; 
		this.stamina = move.getStamina();
    }
	
	public void useStamina() {this.stamina-=1;}
	public int getStamina() {return(this.stamina);}
	public MovesSuper getMove() {return this.move;}
}