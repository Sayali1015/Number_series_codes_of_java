public class SwappingWithoutArray {
    public static void main(String[] args) {
        int [] arr = {100,900,600,500,200};
        int start = 0;
        int end = arr.length -1;

        while (start < end){
            arr[start] = arr[start] ^ arr[end];
            arr[end] = arr[start] ^ arr[end];
            arr[start] = arr[start] ^ arr[end];
            start++;
            end--;
        }
        for(int res : arr){
            System.out.print(res + " ");
        }
    }
}
