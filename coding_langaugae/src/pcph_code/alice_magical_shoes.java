package pcph_code;
import java .util. Scanner;

public class alice_magical_shoes {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n ;
		n = sc.nextInt();
		int count =0;
		for (int i=0;i<n;i++) {
			int stairs;
			stairs=sc.nextInt();
			if(stairs%3==0) {
				count++;
			}
			
		}
		System.out.println(count);
		
		
		
		

	}

}
