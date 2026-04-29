package objects;

public class Guards extends NPCs {
	// guards are attached to rooms and defend pesky spies from stealing codes
	// perception and stealth are the same thing
	private int perception;
	
	public Guards(String name, int physical, int perception) {
		super(name, physical);
		this.perception = perception;
	}

	public int getPerception() {
		return perception;
	}

	public void setPerception(int perception) {
		this.perception = perception;
	}
	
}
