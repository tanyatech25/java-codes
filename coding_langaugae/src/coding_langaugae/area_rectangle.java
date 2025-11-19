package coding_langaugae;
import java.util.Scanner;
public class area_rectangle {

	public static void main(String[] args) {
		int length;
		int breadth;
		int sum;
		Scanner ar=new Scanner(System.in);
		System.out.println("Enter the value of length");
		length=ar.nextInt();
		System.out.println("Enter the value of breadth");
		breadth=ar.nextInt();
		sum=length*breadth;
		System.out.println(sum);
		
		
	}

}
