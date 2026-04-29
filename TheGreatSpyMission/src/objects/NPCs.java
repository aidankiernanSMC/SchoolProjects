package objects;

public abstract class NPCs {
	// abstract class, all NPCs have a name and a physical stat for dmg
	private String name;
	private int physical;
	
	
	public NPCs(String name, int physical) {
		this.name = name;
		this.physical = physical;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getPhysical() {
		return physical;
	}


	public void setPhysical(int physical) {
		this.physical = physical;
	}
	
	
	
	
	
	
	
}
