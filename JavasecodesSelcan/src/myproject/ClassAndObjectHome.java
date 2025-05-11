package myproject;

public class ClassAndObjectHome {
    public static void main(String[] args) {
        // İlk Person obyekti yarat
        Person person1 = new Person();
        person1.id = 1;
        person1.name = "Leyla";
        person1.surname = "Əhmədova";
        person1.age = 22;
        person1.phone = "0501234567";
        
        // İkinci Person obyekti yarat
        Person person2 = new Person();
        person2.id = 2;
        person2.name = "Nigar";
        person2.surname = "Hüseynova";
        person2.age = 28;
        person2.phone = "0709876543";
        
        // Hər iki obyektin məlumatlarını çap et
        System.out.println("Birinci Şəxs:");
        System.out.println("ID: " + person1.id);
        System.out.println("Ad: " + person1.name);
        System.out.println("Soyad: " + person1.surname);
        System.out.println("Yaş: " + person1.age);
        System.out.println("Telefon: " + person1.phone);
        
        System.out.println("\nİkinci Şəxs:");
        System.out.println("ID: " + person2.id);
        System.out.println("Ad: " + person2.name);
        System.out.println("Soyad: " + person2.surname);
        System.out.println("Yaş: " + person2.age);
        System.out.println("Telefon: " + person2.phone);
    }
}

