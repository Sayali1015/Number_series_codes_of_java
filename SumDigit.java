 import java.util.Scanner;
	class SumDigit
	{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = scan.nextInt(); // 1234
		int sum = 0;  // sum 0 nhi hu shkate
		int temp = num;   // temp variable madhe number store honar ex : 1234
		
		while (temp != 0) {
			int digit = temp % 10; //Get last digit    // 4 , 3 ,2 ,1
			sum += digit;		// Add digit to sum  4+3+2+1
			temp /= 10;			//Remove last digit  
		}
			System.out.println("Sum of digits of  " + num  +   "  is : " + sum); 
		}	
	} 




