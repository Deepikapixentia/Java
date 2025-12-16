package controlflow_jump_statements;

public class Break2 {

	public static void main(String[] args) {
		
		for(int j=1; j<=10; j++) {
			System.out.println("hi");
				
		for (int i=1; i<=10; i++) {
			if(i==5) {
				break;
			}
			System.out.println(i+ "\t" + j); // we will get up to 4
		}               //   \t - we display the tab space

	}
	}
}
