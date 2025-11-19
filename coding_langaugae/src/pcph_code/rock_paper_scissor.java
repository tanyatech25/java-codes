package pcph_code;
import java.util.Scanner;
public class rock_paper_scissor {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String M;
		System.out.println("choose the move");
		M = sc.nextLine();
		switch(M) {
		case "Rock" :
			System.out.println("rock beats scissor");
			break;
		case "Scissor" :
			System.out.println(" scissor beat paper");
			break;
		case "Paper" :
			System.out.println("paper beats rocks")
	
			
		}
		


	}

}
