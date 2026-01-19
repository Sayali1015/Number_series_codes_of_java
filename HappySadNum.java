import java.util.Scanner;
class HappySadNum 
{
	public static void main(String[] args) 
	{
		Scanner scan= new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num = scan.nextInt();
		
		
		while(true){
		int sum =0;
		int rem =0;
		
		
		while (num !=0)
		{
		rem = num% 10;
			int sq = rem * rem;
			sum = sum + sq;
			num = num/10;
		}
		
		
	if (sum ==1)
	{
		System.out.println("Happy Number");
		break;
	}
	
	else if (sum == 4)
	{
		System.out.println("Sad Number");
		break;
	}
		num = sum;		
		}
	}
}


