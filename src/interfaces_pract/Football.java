package interfaces_pract;

public class Football implements Playable{

	@Override
	public void Play() {
		System.out.println("Playing Football");
		
	}

	@Override
	public String Greet() {
		return null;
	}
	
//	public void Football() {}-- taking as normal method if we give the void/return type
	
	/*
	 * public Football() { }
	 */
	
	public Football(String classname) {
		System.out.println(classname);
	}

}
