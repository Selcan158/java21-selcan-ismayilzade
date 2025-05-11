package myproject;
public class MethodsReturn {
    public static void main(String[] args) {
        // Calculator sinifindən obyekt yarat
        Calculator calculator = new Calculator();
        
        // average metodunu 2 dəfə çağırıb, nəticələri çap et
        int result1 = calculator.average(10, 20); // Birinci cüt ədəd
        int result2 = calculator.average(30, 50); // İkinci cüt ədəd
        
        // Nəticələri konsola çap et
        System.out.println("Ədədi ortası 10 və 20: " + result1);
        System.out.println("Ədədi ortası 30 və 50: " + result2);
    }
}
