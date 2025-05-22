package d9;

public class ClassAndObjectHome {

	public static void main(String[] args) {
		

		        // Birinci şəxs üçün obyekt
		        Person person1 = new Person();
		        person1.id = 1;
		        person1.name = "Elvin";
		        person1.surname = "Əliyev";
		        person1.age = 25;
		        person1.phone = "+994501112233";

		        // İkinci şəxs üçün obyekt
		        Person person2 = new Person();
		        person2.id = 2;
		        person2.name = "Aygün";
		        person2.surname = "Məmmədova";
		        person2.age = 30;
		        person2.phone = "+994551234567";

		        // Məlumatların konsola çapı
		        System.out.println("Birinci şəxs:");
		        System.out.println("ID: " + person1.id);
		        System.out.println("Ad: " + person1.name);
		        System.out.println("Soyad: " + person1.surname);
		        System.out.println("Yaş: " + person1.age);
		        System.out.println("Telefon: " + person1.phone);

		        System.out.println("\nİkinci şəxs:");
		        System.out.println("ID: " + person2.id);
		        System.out.println("Ad: " + person2.name);
		        System.out.println("Soyad: " + person2.surname);
		        System.out.println("Yaş: " + person2.age);
		        System.out.println("Telefon: " + person2.phone);
		    }
		}

	