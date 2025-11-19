package coding_langaugae;

public class instance_static {
	int sum(int a ,int b) {
		System.out.println(a+b);
		return a+b;
	}
	double sum(int a , float b , double c) {
		return a+b+c;
	}
	

	public static void main(String[] args) {
	instance_static g=new instance_static();
	g.sum( 3, 5);
	System.out.println(g.sum(2, 56.3f,45.356));
	
	
		
		
	}

}
