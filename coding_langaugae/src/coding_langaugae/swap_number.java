package coding_langaugae;
import java.util.Scanner;

public class swap_number {

	public static void main(String[] args) {
		int a;
		int b;
	
		Scanner sa=new Scanner(System.in);
		System.out.println("Enter the value of a:");
		a=sa.nextInt()
;		System.out.println("Enter the value of b:");
		b=sa.nextInt();
		int temp = a;
		a = b;
		b = temp;
		System.out.println("Ater swaping:");
		System.out.println("a="+a);
		System.out.println("b="+b);
		
	
		
		
		
	

	}

}
