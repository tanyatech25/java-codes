package lec_2;
//Create a class Greeting with a method sayHello() that takes your name as a parameter and prints:
public class Greeting {
	public void sayHello(String name ) {
		System.out.println("Hello,"+name +"!Welcame to java programming .");
	}

	public static void main(String[] args) {
		Greeting obj=new Greeting();
		obj.sayHello("Tanya Agrawal ");
	}

}
