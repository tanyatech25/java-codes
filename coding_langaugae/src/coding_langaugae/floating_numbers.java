package coding_langaugae;
import java.util.Scanner;

public class floating_numbers {

	public static void main(String[] args) {
		float num1,num2;
		float sum;
		Scanner sc=new Scanner(System.in);
		num1=sc.nextFloat();
		System.out.print("Enter the value of num1");
		num2=sc.nextFloat();
		System.out.print("Enter the value of num2");
		sum=num1*num2;
		System.out.println("sum of all the number" + sum);
		

	}

}
