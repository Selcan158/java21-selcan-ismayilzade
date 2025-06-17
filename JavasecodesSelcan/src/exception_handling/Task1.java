package exception_handling;

public class Task1 {
	
	    public static void edediYoxla(int eded) throws IllegalArgumentException {
	        if (eded < 0) {
	            throw new IllegalArgumentException("Mənfi ədəd olmaz: " + eded);
	        } else {
	            System.out.println("Ədəd düzgündür: " + eded);
	        }
	    }

	    public static void main(String[] args) {
	        try {
	            edediYoxla(-7); 
	        } catch (IllegalArgumentException exception) {
	            System.out.println("Exception: " + exception.getMessage());
	        }
	    }
	}
