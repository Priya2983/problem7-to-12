10)  Armstrong number 
    1)	input = 153 =>  1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153 
	output = Armstrong
    2)  input = 370: 3^3 + 7^3 + 0^3 = 27 + 343 + 0 = 370 
	output = Armstrong
    3)  input 120 =>
	output = not Armstrong
    4)  input = 407: 4^3 + 0^3 + 7^3 = 64 + 0 + 343 = 407 
	output = Armstrong
    5)  input = 1634 => 1^4 + 6^4 + 3^4 + 4^4 = 1 + 1296 + 81 + 256 = 1634 
	output = Armstrong

Answer:import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int temp = num;
        int count = 0;
        int sum = 0;

        // Count the number of digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = num;

        // Calculate the sum of each digit raised to the power of count
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + (int) Math.pow(digit, count);
            temp = temp / 10;
        }

        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong Number");
        }

        sc.close();
    }
}