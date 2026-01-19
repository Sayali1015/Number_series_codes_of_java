import java.util.Scanner;

class UpperLower {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter an alphabet:");

        String input = scan.next();  // get the input as string
        char ch = input.charAt(0);   // extract first character

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println(ch + " is an upper case letter");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println(ch + " is a lower case letter");
        } else {
            System.out.println("It is not an alphabet");
        }
    }
}
