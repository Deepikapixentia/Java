package stringsprat;

public class FirstNonRepeatingChar {

	public static void main(String[] args) {
		
		String str="deepikadatla";
		char ch;
		
		for(int i=0; i<str.length(); i++) {
			ch=str.charAt(i);
			if(str.indexOf(ch)==str.lastIndexOf(ch)) {
				System.out.println("The first non repeating char is "+ ch);
				break;
			}
			if(i==str.length()-1) {
				System.out.println("There are no non reapeting chars");
			}
		}

	}

}
