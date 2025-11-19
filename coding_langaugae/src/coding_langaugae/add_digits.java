package coding_langaugae;
import java.util.Scanner;

public class add_digits {

	public static void main(String[] args) {
		int number;
		System.out.println("Enter the numbers to find the sum of digits:");
		Scanner sc=new Scanner(System.in);
		number =sc.nextInt();
		int sum = 0;
		while(number>0) {
			int lastdigit = number %10;
			number= number/10;
			sum = sum+lastdigit;	
			
		}
		System.out.println("Sum of all digit is"+sum);
		

	}

}
