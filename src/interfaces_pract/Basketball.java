package interfaces_pract;

//public class Basketball implements Football, Playable{
//The type Football cannot be a superinterface of Basketball; a superinterface must be an interface
// to over come this am creating a interface
	
public class Basketball implements Cricket, Playable{
// we can achieve multiple inheritance with 2 interfaces using implements	
	

	@Override // football
	public void Play() {
		System.out.println("Playing football");
		
	}

	@Override // football
	public String Greet() {
		
		return null;
	}

	@Override // Cricket interface
	public void match() {
		System.out.println("The cricket game is paid by "+maxPlayers+" members at "+gameType);
	}	
	
}
