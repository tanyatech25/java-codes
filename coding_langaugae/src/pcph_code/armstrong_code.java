package pcph_code;
import java.util.Scanner;
public class armstrong_code {


		public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Taking input from user
	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();
	        sc.close();

	        // Check Armstrong
	        if (isArmstrong(num)) {
	            System.out.println(num + " is an Armstrong number.");
	        } else {
	            System.out.println(num + " is NOT an Armstrong number.");
	        }
	    }

	    static boolean isArmstrong(int n) {
	        int original = n;
	        int sum = 0;

	        // Count digits
	        int digits = String.valueOf(n).length();

	        // Sum of each digit raised to power of total digits
	        while (n != 0) {
	            int digit = n % 10;
	            sum += Math.pow(digit, digits);
	            n /= 10;
	        }

	        return sum == original;
	    




		}


	
	}


