package myproject;

public class ClassAndObject {

	public static void main(String[] args) {
		
		        // 1-ci kitab: Elxan Elatlı - Adsız Tablo
		        Book book1 = new Book();
		        book1.id = 1;
		        book1.name = "Adsız Tablo";
		        book1.author = "Elxan Elatlı";
		        book1.pageCount = 323;
		        book1.description = "Detektiv janrında yazılmış əsərdə sirli bir tablo ətrafında baş verən hadisələr təsvir olunur.";

		        // 2-ci kitab: Guillaume Musso - Kağız Qız
		        Book book2 = new Book();
		        book2.id = 2;
		        book2.name = "Kağız Qız";
		        book2.author = "Guillaume Musso";
		        book2.pageCount = 439;  // düzəldildi
		        book2.description = "Əsərdə reallıq və fantaziya arasındakı sərhədlər itir və yazıçı ilə qəhrəmanı arasında maraqlı bir əlaqə yaranır.";

		        // Kitab 1-in məlumatları
		        System.out.println("Kitab 1:");
		        System.out.println("ID: " + book1.id);
		        System.out.println("Ad: " + book1.name);
		        System.out.println("Müəllif: " + book1.author);
		        System.out.println("Səhifə sayı: " + book1.pageCount);
		        System.out.println("Təsvir: " + book1.description);

		        // Kitab 2-nin məlumatları
		        System.out.println("\nKitab 2:");
		        System.out.println("ID: " + book2.id);
		        System.out.println("Ad: " + book2.name);
		        System.out.println("Müəllif: " + book2.author);
		        System.out.println("Səhifə sayı: " + book2.pageCount);
		        System.out.println("Təsvir: " + book2.description);
		    }
		

	}
