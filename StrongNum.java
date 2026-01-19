import java.util.Scanner;
class StrongNum 
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num = scan.nextInt();
		
		int temp=num;
		int sum =0;
		while(num != 0){
			int rem = num % 10;
			int fact = 1;
			for(int i = 1; i <=rem ; i++){
				fact = fact * i;
			}
			sum = sum + fact;
			num = num/10;
		}
		if (temp == sum)
		{
			System.out.println(temp + " Strong Number " + sum);
		}
		else{
				System.out.println(temp + " is not a strong number " + sum);
		}
	}
}

