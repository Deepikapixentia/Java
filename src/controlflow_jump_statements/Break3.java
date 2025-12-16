package controlflow_jump_statements;

public class Break3 {

	public static void main(String[] args) {

		for (int j = 1; j <= 10; j++) {
			if (j == 3) {
				break;
			} // we will get i up to 4, j up to 2

			for (int i = 1; i <= 10; i++) {
				if (i == 5) {
					break;
				}
				System.out.println(i + "\t" + j); // we will get i up to 4, j up to10
			} // \t - we display the tab space

		}
	}
}
