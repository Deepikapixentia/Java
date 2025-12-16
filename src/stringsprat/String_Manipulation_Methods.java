package stringsprat;

public class String_Manipulation_Methods {

	public static void main(String[] args) {
		String st1 = "Deepika";
		String st2 = "lakkamraju";
		String st3 = "    LAKKAMRAJU    ";
		
		System.out.println(st1.charAt(3));
		System.out.println(st2.concat(st1));
		System.out.println(st3.trim());
		System.out.println(st2.replace('m', 'M'));
		System.out.println(st2.replaceAll("lakkamraju", "Datla"));
		System.out.println(st2.toUpperCase());
		System.out.println(st3.toLowerCase());
		System.out.println(st2.substring(5));
		System.out.println(st2.subSequence(2, 6));

	}

}
