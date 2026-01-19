import java.util.Scanner;
class AvgFactors 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num = scan.nextInt();
		int sum = 0; // to store factors 
		int count = 0; // to count factors
		
		System.out.println("Factors of  " + num  + "  are :");
		for (int i = 1 ; i <= num ; i++ )
		{
			if (num % i == 0)
			{
				sum = sum + i;
				count++;
			}
		}
				int avg = sum/count;
		System.out.println("Avg of the factors is : " + avg);
	}
}
