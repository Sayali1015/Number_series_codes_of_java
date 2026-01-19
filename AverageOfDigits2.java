import java.util.Scanner;

class AverageOfDigits2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter a number:");
    int num = sc.nextInt();  // User input

    int sum = 0;     // To store total of digits
    int count = 0;   // To count digits

    while(num != 0) {
      int digit = num % 10;   // Get last digit
      sum = sum + digit;      // Add digit to sum
      count++;      // Count the digit
      num = num / 10;         // Remove the last digit
    }

    int average = sum / count;  // Calculate average

    System.out.println("Average of digits: " + average);
  }
}
