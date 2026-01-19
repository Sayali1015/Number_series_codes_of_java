import java.util.Scanner;
class SecondSmallestNum 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Number: ");
		int num = scan.nextInt(); // Example: 123
		
		int small = num % 10; 
		int small2 = 9; // Better than 0
		num = num / 10;
		int rem;

		while (num != 0)
		{
			rem = num % 10;
		
			if (rem < small)
			{
				small2 = small;
				small = rem;
			}
			else if (rem < small2 && rem != small)
			{
				small2 = rem;
			}
			
			num = num / 10;
		}	

		System.out.println("The 1st smallest Number is : " + small);
		System.out.println("The  2nd second smallest Number is : " + small2);
	}
}
