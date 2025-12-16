package encapsulation;

public class Clock {
	// instance variable
	private int hr,mi,se;
	
	// go to the source-generate getters and setters-select all and generate
		// automatically all these will be generated
	
	public int getHr() {
		return hr;
	}

	public void setHr(int hr) {
		this.hr = hr;
	}

	public int getMi() {
		return mi;
	}

	public void setMi(int mi) {
		this.mi = mi;
		
	}

	public int getSe() {
		return se;
	}

	public void setSe(int se) {
		this.se = se;
		
	System.out.println("time in clock class");
	System.out.printf("%02d:%02d:%02d", hr,mi,se);
	}

	
	

}
