public class RemoveDuplicatesArray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 1, 5};
        boolean[] seen = new boolean[100]; // size based on values
        int[] result = new int[arr.length];
        int index = 0;

        for (int num : arr) {
            if (!seen[num]) {
                result[index++] = num;
                seen[num] = true;
            }
        }

        // print result
        for (int i = 0; i < index; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
