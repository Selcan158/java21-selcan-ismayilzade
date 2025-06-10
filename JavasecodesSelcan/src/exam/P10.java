package exam;

public class P10 {

	public static void main(String[] args) {
		String text = "salam dünya";
		int count = 0;

		for (int i = 0; i < text.length(); i++) {
		    char ch = text.charAt(i);
		    if ("aeiouəıöü".indexOf(ch) != -1) {
		        count++;
		    }
		}
		System.out.println("Saitlərin sayı: " + count);

	}

}
