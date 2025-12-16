package arrays;

public class TwoDimArray {

	public static void main(String[] args) {
		String[][] s = new String[2][3]; // rows columns
		System.out.println("Rows lenght is " + s.length);
		System.out.println("1st row Columns lenght is " + s[0].length);

		System.out.println("----------------------------------");

		// 1st row data
		s[0][0] = "Deepika"; // 1st column
		s[0][1] = "Phenomecloud"; // 2nd column
		s[0][2] = "QA"; // 3rd column

		// 2nd row data
		s[1][0] = "lakkamraju"; // 1st column
		s[1][1] = "Pixentia"; // 2nd column
		s[1][2] = "Test Automation engineer"; // 3rd column

		for (int i = 0; i < s.length; i++) { // row loop
			for (int j = 0; j < s[i].length; j++) { // column loop

				System.out.print(s[i][j] + "  ");
			}
			System.out.println();
		}
	}
}
