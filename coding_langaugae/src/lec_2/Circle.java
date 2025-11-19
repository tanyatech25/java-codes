package lec_2;
// 5. Create a class Circle with a method calculateArea() that calculates and print the area of circle .
public class Circle {
	public void calculateArea() {
		
		int radius = 7;
		double pi = 3.14;
		double Area =  pi*radius*radius;
		System.out.println("Area= "+ Area);
	}
	public static void main(String[] args) {
		Circle obj=new Circle();
		obj.calculateArea();
	}
		
	

}
