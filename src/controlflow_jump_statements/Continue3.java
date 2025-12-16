package controlflow_jump_statements;

public class Continue3 {

	public static void main(String[] args) {

		for (int j = 1; j <= 5; j++) {
			if (j == 3) {
				continue;
			} // we will get i up to 4, j up to 2

			for (int i = 1; i <= 5; i++) {
				if (i == 3) {
					continue;
				}
				System.out.println(i + "\t" + j); // we will skip i=3 and entire j3
			}

		}
	}
}
