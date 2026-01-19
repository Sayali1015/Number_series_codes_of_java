import java.util.Scanner;

class SumFactor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = scan.nextInt();

        int sum = 0; // extra variable create kele ahe, to store the sum of the factor
		
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                sum = sum+ i;
            }
        }

        System.out.println("The summation of factors is: " + sum);
    }
}
