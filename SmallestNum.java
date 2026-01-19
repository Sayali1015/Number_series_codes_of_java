import java.util.Scanner;
class SmallestNum 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int num = scan.nextInt() ; // 123
		
		int small = num % 10;
		num = num / 10;
		int rem = 0;
		while (num != 0)
		{
			rem= num %10;
		
			if (small > rem)
			{
				small = rem;
			}
			num = num /10;
		}	
			System.out.println("The smallest Number is : " + small);
	}
}
