package pcph_code;
import java.util.Scanner;

public class vowel_consonent {

	public static void main(String[] args) {

   Scanner sc= new Scanner(System.in);

      char ch;
           
      System.out.println("Enter a single alphabet character: ");
      ch = sc.next().charAt(0);

            if (ch >= 'a' && ch <= 'z') {
           
            	if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println(ch + " is a vowel.");
            }
            else if(ch!='a'|| ch!='e' ||ch != 'i' || ch != 'o' || ch != 'u' ) {
            	System.out.println(ch + " is a consonant.");
            }
        } else {
            System.out.println("Not an alphabet.");
        }
            

       
    }
}

