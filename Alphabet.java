import java.util.Scanner;

class Alphabet {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter an alphabet:");

        char ch = scan.next().charAt(0);  // get the input as string
        if (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z' ) {
            System.out.println(ch + " is an alphabet");
        } 
        else if(ch >= '0' && ch <= '9') {
            System.out.println(ch + "is a number");
        }
        else {
            System.out.println("It is a Special Charater");
        }
    }
}
