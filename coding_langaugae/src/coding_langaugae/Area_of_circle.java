package coding_langaugae;
import java.util.Scanner;

public class Area_of_circle {

	public static void main(String[] args) {
		double radius;
		double area_of_circle;
		Scanner ac=new Scanner (System.in);
		System.out.println("Enter the value of radius");
		radius=ac.nextInt();
		area_of_circle=22/7*radius*radius;
		System.out.println("area_of_circle="+ area_of_circle);
		
		

	}

}
