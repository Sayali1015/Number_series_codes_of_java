import java.util.Scanner;
class RajaRani {
    public static void main (String [] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = scan.nextInt();
        if (num % 3 == 0 && num % 5 == 0){
            System.out.println( "Raja Weds Rani");
        }
        else if (num % 3 == 0){
            System.out.println("Raja");
        }
        else if (num % 5 == 0 ){
            System.out.println("Rani");
        }
        else {
            System.out.println("no wedding");
        }
            
        
    }
    
}
