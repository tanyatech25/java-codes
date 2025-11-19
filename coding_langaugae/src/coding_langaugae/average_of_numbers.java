package coding_langaugae;
import java.util.Scanner;
public class average_of_numbers {

	public static void main(String[] args) {
		int count;
		System.out.println("enter the count numbers:");
		Scanner sc=new Scanner(System.in);
		count= sc.nextInt();
		int number , sum =0 ;
		float average;
		average = sc.nextFloat();
		for(int i  = 0; i<count; i++) {
			number = sc.nextInt();
			sum = sum+number;
			
		}
		average = sum/count;
		System.out.println("sum of enterd numbers:"+sum);
		System.out.println("sum of entered numbers :"+average);

	}

}
