public class MatrixAddition {
    public static void main(String[] args) {
        int [][] a = {{1,2},{4,7}};
        int [][] b = {{7,8},{4,9}};
        int [][] sum = new int [2][2];

        for (int i = 0; i < 2; i++){
            for (int j = 0; j < 2; j++){
                sum [i][j] = a[i][j] + b [i][j]; 
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
    }
}
