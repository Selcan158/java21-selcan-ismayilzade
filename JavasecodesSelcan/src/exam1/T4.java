package exam1;

public class T4 {

	public static void main(String[] args) {
		
		        int eded = 17;

		        boolean sade = true;

		        if (eded <= 1) {
		            sade = false; 
		        } else {
		            for (int i = 2; i <= eded / 2; i++) {
		                if (eded % i == 0) {
		                    sade = false;
		                    break; 
		                }
		            }
		        }

		        if (sade) {
		            System.out.println(eded + " sadə ədəddir.");
		        } else {
		            System.out.println(eded + " sadə ədəd deyil.");
		        }
		    }
		}
