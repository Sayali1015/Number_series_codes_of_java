import java.util.Scanner;
class  FactorsNum
{
	public static void main(String[] args) 
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter th number");
		int num = scan.nextInt();
		
		for (int i =1 ; i <= num ; i++ ){
			if(num% i==0){
					System.out.println(i+ " is a Factor of " + num);
			}
		}
		
	}
}
