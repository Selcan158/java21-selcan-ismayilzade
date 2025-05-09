package l4;

public class ders4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
				// 1. 1.1 və 5 aralığında olan tam ədədləri konsola çap edən
				for (int i = 1; i <= 5; i++) {
				    System.out.println(i);
				}

				// 2. İki ədədi cəmləyən və nəticəsini konsola çıxardan
				int a = 10; // öz ədədini yaza bilərsən
				int b = 5; // öz ədədini yaza bilərsən
				int cem = a + b;
				System.out.println("İki ədədin cəmi: " + cem);

				// 3. İki ədədi bir-birinə vuran və nəticəsini konsola çıxardan
				int hasil = a * b;
				System.out.println("İki ədədin hasilı: " + hasil);

				// 4. Çevrənin radiusuna görə onun uzunluğunu hesablayan
				double radius = 2.1; // istədiyin radiusu buraya yaz
				double pi = 3.14;
				double uzun = 2 * pi * radius;
				System.out.println("Çevrənin uzunluğu: " + uzun);

				// 5. 1-100 aralığında olan bütün tam ədədlərin cəmini tapan
				int sum = 0;
				for (int i = 1; i <= 100; i++) {
				    sum += i;
				}
				System.out.println("1-dən 100-ə qədər ədədlərin cəmi: " + sum);

				// 6. Verilmiş istənilən ədədin cüt olub-olmamasını yoxlayan
				int number = 10; // buraya yoxlamaq istədiyin ədədi yaz
				if (number % 2 == 0) {
				    System.out.println(number + " cütdür.");
				} else {
				    System.out.println(number + " təkdir.");
				}


			}

		


	}
