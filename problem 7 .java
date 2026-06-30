 7) Count the Number of Factors of a Given Number from 1 to number itself
	input = 12
	Output: 6

	input = 5
	output = 2

Answer:import java.util.Scanner;

public class CountFactors {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int count = 0;

        // Count the factors
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }

        System.out.println("Number of factors = " + count);

        sc.close();
    }
}