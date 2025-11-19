package pcph_code;
import java.util.Scanner;

public class reversing_the_sonsor_log {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] readings = new int[n];

        
        for (int i = 0; i < n; i++) {
            readings[i] = sc.nextInt();
        }

       
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(readings[i]);
            if (i > 0) {
                System.out.print(" ");
            }
        }

       
    }
}


