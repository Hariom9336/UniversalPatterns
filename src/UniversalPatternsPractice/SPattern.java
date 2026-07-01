package UniversalPatternsPractice;

public class SPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 7;

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {

				if ((i == 0 && j > 1 && j < n - 2) ||                 // Top curve
					(i == n / 2 && j > 1 && j < n - 2) ||           // Middle curve
					(i == n - 1 && j > 1 && j < n - 2) ||           // Bottom curve
					(j == 1 && i > 0 && i < n / 2) ||               // Upper left curve
					(j == n - 2 && i > n / 2 && i < n - 1)) {       // Lower right curve

					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}

	}

}
