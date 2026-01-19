public class CountChar {
    public static void main(String[] args) {
        String word = "finally";
        int [] count = new int [256];

        for (char c : word.toCharArray()){
            count[c]++;
        }
        for(int i =0; i < count.length; i++){
            if(count[i] > 0){
                System.out.println((char)i + " : "+ count[i]);
            }
        }
    }
}
