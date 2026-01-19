import java.util.Scanner;
class XylemPhloemNum
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num = scan.nextInt();
		
		int outersum = num % 10;
		num = num/10  ;
		int innersum= 0;
		
		while (num >9)
		{
			innersum = innersum + num%10;
		    num = num / 10;
		}
		outersum=outersum + num;
				System.out.println("Inner Sun is :  " + innersum);
				System.out.println("OutterSun is : "+ outersum);
				
				if (innersum == outersum)
				{
					
				System.out.println(num +" XYLEM ");

				}
				
				else{
				System.out.println(num+" PHLOEM");

				}
	}
}



