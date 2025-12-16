package controlflow_jump_statements;

public class Continue2 {

	public static void main(String[] args) {

		for (int j = 1; j <= 5; j++) {
			System.out.println("hi");

			for (int i = 1; i <= 5; i++) {
				if (i == 3) {
					continue;
				}
				System.out.println(i + "\t" + j); // we will get all 5 j and i3 is skipped
			} // \t - we display the tab space

		}
	}
}
