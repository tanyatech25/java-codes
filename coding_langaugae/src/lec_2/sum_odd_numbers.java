package lec_2;
import java.util.Scanner;

public class sum_odd_numbers {

	public static void main(String[] args) {
		int n ;
		Scanner sc=new Scanner(System.in);
		n = sc.nextInt();
		System.out.println("Enter the value of n ");
		int i = 1, sum = 0;
		while(i<=n) {
		sum+=i;
		i+=2;
		
	}
	System.out.println("sumof odd number =" +sum);
	

}
}
