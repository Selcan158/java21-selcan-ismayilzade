package myproject;

public class Task {
    public static void main(String[] args) {
        int[] numbers = {5, 10, 15, 22, 7, 8, 9, 18, 23, 17};

        System.out.println("Tək ədədlər:");
        for (int number : numbers) {
            if (number % 2 != 0) {
                System.out.println(number);
            }
        }
    }
}