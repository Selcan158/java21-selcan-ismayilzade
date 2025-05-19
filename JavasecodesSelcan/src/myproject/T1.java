package myproject;

import java.util.Random;

public class T1 {
    public static void main(String[] args) {
        Random random = new Random();
        int randomNumber = random.nextInt(21) + 30; // (50 - 30 + 1) = 21
        System.out.println("Təsadüfi ədəd: " + randomNumber);
    }
}
