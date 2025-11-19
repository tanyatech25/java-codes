package pcph_code; 
import java.util.Scanner;


public class temperature_check {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int temp;
		System.out.println("Enetr the value of temperature ");
		temp=sc.nextInt();
		if(temp>0) {
			System.out.println("safe for outdoors activities ");
		}
		else if(temp<=0) {
			System.out.println("too cold for outdoor activities");
		}
		
	}

}
