package myproject;

public class Methods {
    public void printName(int count, String name) {
        for (int i = 0; i < count; i++) {
            System.out.println(name); 
        }
    }

    public static void main(String[] args) {
        Methods methods = new Methods();
        
        methods.printName(3, "Zümrüd");  // "Zümrüd" 3 dəfə çap olunur
        methods.printName(5, "Java");    // "Java" 5 dəfə çap olunur
        methods.printName(2, "Code");    // "Code" 2 dəfə çap olunur
    }
}
