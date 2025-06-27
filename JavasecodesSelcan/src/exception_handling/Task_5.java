package exception_handling;
import java.util.Scanner;

public class Task_5 {
	
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Birinci tam ədədi daxil edin: ");
	        int a = scanner.nextInt();

	        System.out.print("İkinci tam ədədi daxil edin: ");
	        int b = scanner.nextInt();

	        try {
	            int result = a / b;
	            System.out.println("Nəticə: " + result);
	        } catch (ArithmeticException e) {
	            System.out.println("Sıfıra bölmə mümkün deyil!");
	        }

	        scanner.close();
	    }
	}
