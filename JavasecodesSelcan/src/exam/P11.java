package exam;

public class P11 {

	public static void main(String[] args) {
		int[] arr = {10, 5, 7, 20, 1};
		int min = arr[0], max = arr[0];

		for (int i = 1; i < arr.length; i++) {
		    if (arr[i] < min) min = arr[i];
		    if (arr[i] > max) max = arr[i];
		}

		System.out.println("Fərq: " + (max - min));

	}

}
