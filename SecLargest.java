import java.util.Scanner;
class SecLargest 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Number: ");
		int num = scan.nextInt(); // Example: 123
		
		int large = num % 10; 
		int large2 = 0; // Better than 0
		num = num / 10;
		int rem;

		while (num != 0)
		{
			rem = num % 10;
		
			if (rem > large)
			{
				large2 = large;
				large = rem;
			}
			else if (rem < large2 && large != rem)
			{
				large2 = rem;
			}
			
			num = num / 10;
		}	

		System.out.println("The 1st smallest Number is : " + large);
		System.out.println("The  2nd second smallest Number is : " + large2);
	}
}
