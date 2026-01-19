// import java.util.Scanner;
// class MethodEvenOdd
// {
//     public static void main (String [] args)
//     {
//         Scanner scan = new Scanner(System.in);
//         System.out.println("Enter the number");
//         int a =scan.nextInt();
//         String res = EvenOdd(a);
//         System.out.println(a + "is a" +res+ " number" ); 
//     }

//     public static String EvenOdd(int num){
//         if (num % 2== 0){
//             return "Even";
//         }
//         else {
//             return "Odd";
//         }
//     }
// }

class MethodEvenOdd
{
    public static void main(String[] args) 
    {
       int a = 10;
        String res = test(a);
        System.out.println(res);
    }

    public static String test (int a)
    {
        if  (a % 2 ==0){
           return "even";
        } 
        else{
            return "odd";
        }
    }
}