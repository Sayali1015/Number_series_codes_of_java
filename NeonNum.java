import java.util.Scanner;
class  NeonNum
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num = scan.nextInt();
		int sqrt = num *num;
		int sum = 0;
		while (sqrt != 0)
		{
			sum = sum + sqrt ;
			sqrt=sqrt/10;
		}
		if(sum == num)
					System.out.println(num+ " is a neon number ");

		else 
					System.out.println(num+" is not a neon number ");
	}
}
