public class RemovingDuplicates {
    public static void main(String[] args) {
        String word= "Sayali";
        boolean [] seen = new boolean[256];
        String result = " ";

        for (char c : word.toCharArray()){
            if (!seen[c]){
                result = result + c;
                seen [c] = true;
            }
        }
        System.out.println(result);
    }
}
