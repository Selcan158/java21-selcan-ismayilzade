package myproject;

import java.util.Random;

public class T2 {
    public static void main(String[] args) {
        Random random = new Random();

        int[] squareNumbers = {1, 4, 9, 16, 25, 36, 49, 64, 81, 100};
        int index = random.nextInt(squareNumbers.length);
        int number = squareNumbers[index];

        double result = Math.sqrt(number);

        System.out.println("Ədəd: " + number);
        System.out.println("Kökaltı: " + result);
    }
}
