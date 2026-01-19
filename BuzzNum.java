import java.util.Scanner;
class BuzzNum 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num = scan.nextInt();
		if (num %  10 == 7 || num % 7 ==0 )
		{
			System.out.println("Buzz Number");
		} 
		else 
			{
						System.out.println("Not a Buzz Number");

		    }
			
	}
}
