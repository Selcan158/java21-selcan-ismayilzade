package exception_handling;

public class Task2 {

		    public static void metodB() throws Exception {
		        throw new Exception("metodB-də exception baş verdi");
		    }

		    public static void metodA() {
		        try {
		            metodB();
		        } catch (Exception exception) {
		            System.out.println("metodA exception tutdu: " + exception.getMessage());
		        }
		    }

		    public static void main(String[] args) {
		        metodA();
		    }
		}
