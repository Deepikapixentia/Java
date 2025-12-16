package controlflow_jump_statements;

public class Break4 {

	public static void main(String[] args) {

		label: 
		for (int j = 1; j <= 10; j++) {
			for (int x = 1; x <= 5; x++) {
				for (int i = 1; i <= 10; i++) {
					if (i == 4) {
						break label; // i want break the 1st loop from 3rd loop
					}

			System.out.println(i + "\t" + j + "\t" + x); // we will get i up to 4, j up to10
				} 
			}
		}
	}
}
