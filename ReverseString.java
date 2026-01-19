public class ReverseString {
    public static void main(String[] args) {

        String word = "Programming";
        String rev = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            rev = rev + word.charAt(i);
        }

        System.out.println("Reverse String is: " + rev);
    }
}

