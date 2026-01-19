// import java.util.Scanner;
// class ArmStrongNum 
// {
// 	public static void main(String[] args) 
// 	{
// 		Scanner scan = new Scanner(System.in);
// 		System.out.println("Enter the number: ");
// 		int num = scan.nextInt();
// 		int num1 = num;
// 		int num2 = num1;
// 		int count = 0;
// 		int sum = 0;
		
// 		// step 1 : count the digits 
// 		 while (num !=0)
// 		 {
// 			 count++;
// 			 num = num/10;
// 		 }
		 
// 		 // step 2 : Extract each digits and power it with count 
// 		 while ( num1 !=0)
// 		 {
// 			int rem =num1%10;
// 			int pow = 1;
// 			for(int i= 1; i<=count; i++){
// 				pow =pow *rem;
// 			}
// 			sum = sum + pow;
// 			num1=num1/10;
// 		 }
// 		 if (num2 == sum)
// 		 {
// 			 		 System.out.println(num2 + " is a Armstrong number");

// 		 } else{
// 				 System.out.println(num2 + " is not a Armstrong number");
// 		 }
	
// 	}
// }

class ArmStrongNum {
    public static void main(String[] args) {

        int num = 153;
        int temp = num;
        int sum = 0;

        while (num > 0) {
            int r = num % 10;
            sum = sum + r * r * r;
            num = num / 10;
        }

        if (sum == temp) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }
    }
}

