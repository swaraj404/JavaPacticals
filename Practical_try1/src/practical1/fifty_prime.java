package practical1;

public class fifty_prime {
	  public static void main(String[] args) {
	        
	        int count = 1;
	        int num = 2;

	        while (count <= 50) {

	            boolean isPrime = true;

	            for (int i = 2; i <= Math.sqrt(num); i++) {
	                if (num % i == 0) {
	                    isPrime = false;
	                    break;
	                }
	            }

	            if (isPrime) {
	                System.out.print(num + " ");
	                count++;
	            }

	            num++;
	        }
	    }
}


