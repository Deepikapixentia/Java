package stringsprat;

public class OccuranceOfChar {

	
	
	public static void main(String[] args) {
		
		
		
		occuranceOfCharInString("deepika");
		

	}

	private static void occuranceOfCharInString(String str) {
	
		char ch;
		int count=1;
		
		for(int i=0; i<str.length(); i++) {
			ch=str.charAt(i);
			for(int j=i+1; j<str.length(); j++) {
				if(str.charAt(j)==ch) {
					count++;
				}
			}
			
			System.out.println("The char "+ch+" occured "+count+" times.");
		}
		
	}

}
