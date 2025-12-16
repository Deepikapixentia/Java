package stringsprat;

public class String_Check_Methods {

	public static void main(String[] args) {

		String st1 = "Deepika";
		String st2 = "lakkamraju";
		String st3 = "LAKKAMRAJU";
		String st4="";

	
		System.out.println(st2.contains(st3));
		System.out.println(st2.contains("raju"));
		System.out.println(st2.equals(st3));
		System.out.println(st2.equalsIgnoreCase(st3));
		System.out.println(st2.startsWith("lakk"));
		System.out.println(st1.startsWith("p", 3));
		System.out.println(st2.endsWith(st3));
		System.out.println(st2.endsWith("raju"));
		System.out.println(st4.isBlank());
		System.out.println(st4.isEmpty());
	

	}

}
