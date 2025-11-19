package lec_2;
//Create a class SimpleIntrest with a method calculateIntrest() that calculates simple interest .

public class SimpleIntrest {

		public void calculateIntrest() {
			int Principle = 1000;
			int time = 2;
			int Rate = 5;
			int SI = (Principle*time*Rate)/100;
			System.out.println("SI=" + SI);
			
			
		}

		public static void main(String[] args) {
			SimpleIntrest obj=new SimpleIntrest ();
			obj.calculateIntrest();

		}

	}

