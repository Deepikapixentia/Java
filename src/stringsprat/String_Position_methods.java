package stringsprat;

public class String_Position_methods {

	public static void main(String[] args) {
		
		String st1 = "Deepika";
		String st2 = "lakkamraju";
		String st3 = "LAKKAMRAJU";
	
		
		
		System.out.println(st1.length());
		System.out.println(st2.compareTo(st3));
		System.out.println(st2.compareToIgnoreCase(st3));
		System.out.println(st2.hashCode());
		System.out.println(st2.indexOf('m'));
		System.out.println(st2.indexOf(109));// m hash code value
		System.out.println(st2.lastIndexOf('a'));
	

	}

}
