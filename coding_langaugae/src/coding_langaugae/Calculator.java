package coding_langaugae;
import java.util.Scanner;

interface CalculatorInterface {
    default int add(int... nums) {
        int sum = 0;
        for (int n : nums) sum += n;
        return sum;
    }

    default int multiply(int... nums) {
        if (nums == null || nums.length == 0) return 0;
        int prod = 1;
        for (int n : nums) prod *= n;
        return prod;
    }
}

public class Calculator implements CalculatorInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("ADD = " + calc.add(nums));
        System.out.println("MULTIPLY = " + calc.multiply(nums));

        sc.close();
    }
}
