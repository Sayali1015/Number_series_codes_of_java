//  import java.util.Scanner;
// class PrimeNum 
// {
// 	public static void main(String[] args) 
// 	{
// 		Scanner scan = new Scanner(System.in);
// 		System.out.println("Enter the number : ");
// 		int num = scan.nextInt(); 
// 		int count = 0;
// 		if (num <= 0 || num ==1)
// 		{
// 					System.out.println(num +" is not a prime number ");
// 		}
// 		else{
			
		
// 		for(int i =2 ; i <= num/2 ; i++){
// 			if (num % i ==0)
// 			{
// 				count++;
// 				break;
// 			}
// 		}
// 		if (count ==0)
// 		{
// 			System.out.println(num+ " is a prime number");	
// 		}
		
// 		else{
// 			System.out.println(num + " is not a prime number");
// 		}
// 		}
// 	}
// } 


class PrimeNum{
	public static void main(String[] args) {
		int num = 17;
		int count =0;
		for (int i = 1; i <= num; i++){
			if(num % i == 0){
				count++;
			}
		}
			if(count == 2){
				System.out.println("Prime Number");
			}
			else
			{
				System.out.println("Not a Prime Number");
			
		}
	}
}


