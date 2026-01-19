import java.util.Scanner;
class SunnyNum 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number:");
		int num = scan.nextInt();
		int num1 = num+1;
		int res = 0;
		int sq = 0;
		for ( int i  = 1 ; i * i <= num1 ; i++ )
		{
			if(i*i == num1){
				sq = i;
				res = i * i;
				break;
			}
		}
			if(num1 == res){
					System.out.println(num + " is a Sunny number ");
			}
		else {
					System.out.println(num +" is not a Sunny  number ");
		}
	}
}