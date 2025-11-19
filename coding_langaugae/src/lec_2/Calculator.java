package lec_2;
// Create a class Calculator with a method addNumber() that add two numbers and print the result.  
public class Calculator {
	public void addnumber() {
		int a = 40;
		int b =60;
		int sum = a+b;
		System.out.println("sum=" +sum);
	}

	public static void main(String[] args) {
		Calculator obj=new Calculator();
		obj.addnumber();	
		}
	}


