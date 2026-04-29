package objects;

public class Rooms {
	// rooms contain a guard and a code
	private int code;
	private Guards guard;
	
	
	public Rooms(int code, Guards guard) {
		super();
		this.code = code;
		this.guard = guard;
	}
	
	
	public int getCode() {
		return code;
	}
	public void setCode(int code) {
		this.code = code;
	}
	public Guards getGuard() {
		return guard;
	}
	public void setGuard(Guards guard) {
		this.guard = guard;
	}
	
	
	
	
	
}
