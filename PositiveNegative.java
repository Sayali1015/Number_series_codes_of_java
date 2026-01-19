import java.util.Scanner;
class PositiveNegative {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num =scan.nextInt();
        System.out.println(num);
    
    if (num >= 0){
        System.out.println(num + "is a positive number");
    }
    else {
        System.out.println(num + "is a negative number");
    }

}   
}

