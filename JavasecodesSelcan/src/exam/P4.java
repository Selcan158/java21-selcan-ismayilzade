package exam;
import java.util.Scanner;
public class P4 {
public static void main (String []args) {

Scanner input = new Scanner(System.in);
System.out.println("Eded daxil et:");
int number = input.nextInt();
if(number%2 ==0) {
	System.out.println("cutdur:");
}
else {
	System.out.println("Tekdir:");

}
input.close();
}
}