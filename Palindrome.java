// import java.util.Scanner;
// class Palindrome 
// {
// 	public static void main(String[] args) 
// 	{
// 		Scanner scan = new Scanner(System.in);
// 		System.out.println("Enter the Number: ");
// 		int num = scan.nextInt();
		
// 		int temp = num;
// 		int rev = 0;
		
// 		while(num !=0){
// 			int b = num % 10;
// 			rev = rev * 10 + b;
// 			num =num / 10;
// 		}
// 		if (temp == rev)
// 		{
// 			System.out.println("The number is a palindrome number" + temp);
			
// 		}
// 		else {
// 						System.out.println("The number is not a palindrome number " + temp);

// 		}
		
// 	}
// }

	

class Palindrome{
	public static void main (String [] args){
		int num = 1221;
		int temp = num;
		int rev = 0;

		while (num > 0){
			int b = num % 10 ;
			rev = rev * 10 + b;
			num = num / 10;
		}
		if (temp == rev){
			System.out.println(rev + " is a palindrome number");
		}else {
			System.out.println(rev + " is not a palindrome number");
		}
	}
}