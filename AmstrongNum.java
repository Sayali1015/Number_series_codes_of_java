import java.util.Scanner;
class ArmStrongNum 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num = scan.nextInt();
		int num1 = num;
		int count = 0;
		int sum = 0;
		
		// step 1 : count the digits 
		 while (num !=0)
		 {
			 count++;
			 num = num/10;
		 }
		 
		 // step 2 : Extract each digits and power it with count 
		 while ( num1 !=0)
		 {
			int rem =num1%10;
			int pow = 1;
			for(int i= 1; i<=count; i++){
				pow =pow *rem;
			}
			sum = sum + pow;
			num=num/10;
		 }
		 if (sum == num1)
		 {
			 		 System.out.println(num1 + " is a amstrong number");

		 }
		 System.out.println(num1 + " is not a amstrong number");
	}
}
