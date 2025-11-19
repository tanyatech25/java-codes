package coding_langaugae;


interface Greeting {
	    
	    default void sayHello() {
	        System.out.println("Hello from default Greeting!");
	    }
	}

	class EnglishGreeting implements Greeting {
	    
	}

	class SpanishGreeting implements Greeting {
	   
	    @Override
	    public void sayHello() {
	        System.out.println("¡Hola desde SpanishGreeting!");
	    }
	}

	public class Greetings {
	    public static void main(String[] args) {
	        
	        EnglishGreeting eng = new EnglishGreeting();
	        SpanishGreeting spa = new SpanishGreeting();

	        
	        eng.sayHello();  
	        spa.sayHello();  
	    }
	}
		

	


