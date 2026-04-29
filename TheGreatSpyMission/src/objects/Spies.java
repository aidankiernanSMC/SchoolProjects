package objects;

public class Spies extends NPCs {
	// spies are sneaky and have stealth, and dex is a combination of strength and stealth to pickpocket
	// yes your spy can die, even at the beginning
	private int stealth;
	private int dex;
	private boolean dead;
	
	
	public Spies(String name, int physical, int stealth, boolean dead) {
		super(name, physical);
		this.stealth = stealth;
		this.dex = (physical+stealth)/2;
		this.dead = dead;
	}


	public int getStealth() {
		return stealth;
	}


	public void setStealth(int stealth) {
		this.stealth = stealth;
	}


	public int getDex() {
		return dex;
	}


	public void setDex(int dex) {
		this.dex = dex;
	}


	public boolean isDead() {
		return dead;
	}


	public void setDead(boolean dead) {
		this.dead = dead;
	}
	
	
	
	
		
	
	
	
	
	
	
}
