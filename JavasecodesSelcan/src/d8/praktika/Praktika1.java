package d8.praktika;

public class Praktika1 {

	public static void main(String[] args) {
		
		Person[] persons = new Person[4];
		for(int i=0; i < persons.length; i++) {
			persons[i] = new Person(20 + 10*i, "User-"+(i + 1));
		
		}
		for(Person p : persons) {
			p.printInfo();
		
		
}
	}
}