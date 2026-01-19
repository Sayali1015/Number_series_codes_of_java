import java.util.Scanner;
class GreatestCommonDiv{
 public static void main(String [] args){
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter Your first Values: ");
 int num1 = sc.nextInt();
 
 System.out.println("Enter Your second Values: ");
 int num2 = sc.nextInt();
 
 int gcd = 0;
 for(int i=1;i<=num1;i++){
    if(num1%i==0 && num2%i==0){
      gcd=1;
     } 
    }  
    System.out.println("Gcd " +gcd);
   }
  }