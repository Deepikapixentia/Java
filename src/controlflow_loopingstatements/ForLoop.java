package controlflow_loopingstatements;

public class ForLoop {

	public static void main(String[] args) {
		int x;
		for(x=1995;x<=2025;x++) {
			if ((x%4==0 && x%100!=0)||(x%400==0)){
				System.out.println("The "+x+" year is a leap year");
			}
			else {
				System.out.println("The "+x+" year is not a leap year");
			}
		}

	}

}
