 import java.util.Scanner;
class CountDigit 
	{
    public static void main(String[] args)
		{
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int num = scan.nextInt(); // input user kadhun getat 
        int count = 0; // count find karycha ahe tar tho zero ahe ass assume kele ahe 

        if (num == 0) // loop start kele a  that is num = zero 
			{
            count = 1;  // because 0 has 1 digit
            } 
		else 
			{
            while (num != 0)  // num is not equal to zero
				{
                int rem = num % 10; // ek rem variable create kela tychya madhe num % 10 che condition takli means last digit 
                count++; // count atta 0 ahe tar count ++ ni count 1 , count 2 assa hoto until the condition is satisified 
                num = num / 10; // remove the last digits
            }
        }
        System.out.println("The number of digits are: " + count);
    }
} 

