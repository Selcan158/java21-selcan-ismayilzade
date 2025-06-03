package exam;

public class P5 {

	public static void main(String[] args) {
		int[] arr = {22, 43, 19, 81, 30};
		int min = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i];
				}
			}
		System.out.println("Ən kiçik:" +min);
	}

}
