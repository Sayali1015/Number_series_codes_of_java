import java.util.Scanner;
class AvgDigit 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the value:");
		int num1 =  scan.nextInt();
		
		System.out.println("Enter the value:");
		int num2= scan.nextInt();

		System.out.println("Enter the value:");
		int num3= scan.nextInt();
		
		int res = num1 + num2 + num3 / 3;
		double avg = res ;
		
		System.out.println("Average is : " + avg);
	
	}
}
