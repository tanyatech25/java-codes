package coding_langaugae;
import java.util.Scanner;

public class simple_Intrest {
	

	public static void main(String[] args) {
		int p;
		int r;
		int t;
		double SI;
		Scanner si=new Scanner(System.in);
		System.out.println("Enter the value of p");
		p=si.nextInt();
		System.out.println("Enter the value of r");
		r=si.nextInt();
		System.out.println("Enter the value of t");
		t=si.nextInt();
		SI=(p*r*t)/100.0;
		System.out.println("SI="+ SI);
		
		
		
		
		// TODO Auto-generated method stub

	}

}
