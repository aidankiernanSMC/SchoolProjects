package objects;

public class Boss extends Guards {
	// special one of a kind guard with a health bar
	private int health;
	
	public Boss(String name, int physical, int health, int perception) {
		super(name, physical, perception);
		this.health = health;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	
	
}
