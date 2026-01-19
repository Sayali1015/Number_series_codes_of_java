// import java.util.Scanner;
// class  Reverse
// {
// 	public static void main(String[] args) 
// 	{
// 		Scanner scan = new Scanner(System.in);
// 		System.out.println("Enter the number");
// 		int num = scan.nextInt();
// 		int temp = num;
// 		int rev = 0;
		
// 		while(num !=0){
// 			int b = num % 10;
// 			rev = rev * 10 + b;
// 			num =num / 10;
// 		}
// 		System.out.println("The reversed value for" + temp + " is : " + rev );
// 	}
// }

class Reverse{
	public static void main(String[] args) {
		int num = 1015;
		int temp = num;
		int rev = 0;

		while (num != 0){
			int b = num % 10;
			rev = rev * 10 + b;
			num = num / 10;
		}
		System.out.println("The reversed value for " + temp + " is : " + rev );
	}
}