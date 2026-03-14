
public class DiamondPattern {
	public static void main(String[] args) {

		int n = 5; // Number of the rows in upper side diamond

		// upper side diamond
		for (int i = 1; i <= n; i++) {
			// print space
			for (int s = n - i; s >= 1; s--) {
				System.out.print(" ");
			}
			// printing stars
			if (i == 1)
				System.out.print("*");
			else {
				System.out.print("*");
				// space in between stars
				for (int gap = 1; gap <= (2 * i - 3); gap++) {
					System.out.print(" ");
				}
				System.out.print("*");
			}

			System.out.println();
		}
		// lower side diamond logic
		for (int i = n - 1; i >= 1; i--) {
			for (int s = n - i; s >= 1; s--) {
				System.out.print(" ");
			}

			if (i == 1)
				System.out.print("*");
			else {
				System.out.print("*");
				for (int gap = 1; gap <= (2 * i - 3); gap++) {
					System.out.print(" ");
				}
				System.out.print("*");
			}

			System.out.println();
		}
	}
}