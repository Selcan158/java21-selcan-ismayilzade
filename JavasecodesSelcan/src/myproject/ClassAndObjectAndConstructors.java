package myproject;  // Paket adı

// Computer sinifi
class Computer {
    Integer id;
    String brand;
    String model;
    String color;

    // 1. Default constructor
    Computer() {
        this.id = 0;
        this.brand = "Unknown";
        this.model = "Unknown";
        this.color = "Unknown";
        System.out.println("Default Constructor: id = " + id + ", brand = " + brand + ", model = " + model + ", color = " + color);
    }

    // 2. Yalnız model qəbul edən constructor
    Computer(String model) {
        this.model = model;
        this.id = 1;
        this.brand = "Unknown";
        this.color = "Unknown";
        System.out.println("Constructor with model: id = " + id + ", brand = " + brand + ", model = " + model + ", color = " + color);
    }

    // 3. Model və color qəbul edən constructor
    Computer(String model, String color) {
        this.model = model;
        this.color = color;
        this.id = 2;
        this.brand = "Unknown";
        System.out.println("Constructor with model and color: id = " + id + ", brand = " + brand + ", model = " + model + ", color = " + color);
    }
}

// ClassAndObjectAndConstructors sinifi
public class ClassAndObjectAndConstructors {
    public static void main(String[] args) {
        // 3 müxtəlif konstruktor ilə obyektlərin yaradılması
        Computer comp1 = new Computer();  // Default constructor
        Computer comp2 = new Computer("MacBook Air");  // Model qəbul edən constructor
        Computer comp3 = new Computer("HP Pavilion", "Silver");  // Model və color qəbul edən constructor

        // Konsola obyektlərin dəyişənlərinin dəyərlərinin çapı
        System.out.println("comp1: id = " + comp1.id + ", brand = " + comp1.brand + ", model = " + comp1.model + ", color = " + comp1.color);
        System.out.println("comp2: id = " + comp2.id + ", brand = " + comp2.brand + ", model = " + comp2.model + ", color = " + comp2.color);
        System.out.println("comp3: id = " + comp3.id + ", brand = " + comp3.brand + ", model = " + comp3.model + ", color = " + comp3.color);
    }
}
