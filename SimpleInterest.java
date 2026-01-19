import java.util.Scanner;
class SimpleInterest {
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        System.out.println("Enter the Principal :");
        double pricipal=scan.nextDouble();
        System.out.println("Enter the Rate :");
        double rate=scan.nextDouble();
        System.out.println("Enter the years :");
        double year=scan.nextDouble();
        double interest= (pricipal * rate * year)/100;
        System.out.println("Simple Interest is" + interest);
    }
    
}
