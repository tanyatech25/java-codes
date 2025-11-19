package lec_2;
import java.util.Scanner;

public class sum_even_numbers {

	public static void main(String[] args) {
		int n ;
		Scanner sc = new Scanner (System.in);
		n = sc.nextInt();
		System.out.println("enter the value of n");
		int i=2 , sum =0;
		
		while(i<=n) {
			sum += i;
			i+=2;
		}
		System.out.println("sum of even number=" +sum);

		

	}

}
