package coding_langaugae;
import java.util.Scanner;

public class positive_negative_Zero {

	public static void main(String[] args) {
		int n;
		
		System.out.println("Enter the vlaue of n ");
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		if(n >0) {
			System.out.println("Positive");
		}
		else if(n <0) {
			System.out.println("Negative");
		}
		else {
			System.out.println("Zero");
			
		}
		
		
		

	}

}
