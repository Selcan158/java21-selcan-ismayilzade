package myproject;

public class ClassAndObjectAndConstructorsHome {
    public static void main(String[] args) {
        // Default konstruktoru istifadə edərək Employee obyekti yarat
        Employee emp1 = new Employee();
        System.out.println("\nBirinci Employee:");
        System.out.println("ID: " + emp1.id);
        System.out.println("Ad: " + emp1.name);
        System.out.println("Soyad: " + emp1.surname);
        System.out.println("Telefon: " + emp1.phone);
        System.out.println("Ünvan: " + emp1.address);
        System.out.println("Maaş: " + emp1.salary);
        
        // Name parametrini qəbul edən konstruktoru istifadə edərək Employee obyekti yarat
        Employee emp2 = new Employee("Aylin");
        System.out.println("\nİkinci Employee:");
        System.out.println("ID: " + emp2.id);
        System.out.println("Ad: " + emp2.name);
        System.out.println("Soyad: " + emp2.surname);
        System.out.println("Telefon: " + emp2.phone);
        System.out.println("Ünvan: " + emp2.address);
        System.out.println("Maaş: " + emp2.salary);
        
        // Name və Surname parametrini qəbul edən konstruktoru istifadə edərək Employee obyekti yarat
        Employee emp3 = new Employee("Aylin", "Məmmədova");
        System.out.println("\nÜçüncü Employee:");
        System.out.println("ID: " + emp3.id);
        System.out.println("Ad: " + emp3.name);
        System.out.println("Soyad: " + emp3.surname);
        System.out.println("Telefon: " + emp3.phone);
        System.out.println("Ünvan: " + emp3.address);
        System.out.println("Maaş: " + emp3.salary);
        
        // Name, Phone və Salary parametrini qəbul edən konstruktoru istifadə edərək Employee obyekti yarat
        Employee emp4 = new Employee("Aylin", "0501234567", 3000);
        System.out.println("\nDördüncü Employee:");
        System.out.println("ID: " + emp4.id);
        System.out.println("Ad: " + emp4.name);
        System.out.println("Soyad: " + emp4.surname);
        System.out.println("Telefon: " + emp4.phone);
        System.out.println("Ünvan: " + emp4.address);
        System.out.println("Maaş: " + emp4.salary);
    }
}
