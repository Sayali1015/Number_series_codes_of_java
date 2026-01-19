public class MultiplicationMtraix {
    public static void main(String[] args) {
        int [][] a = {{1,4},{6,10}};
        int [][] b = {{7,1},{4,9}};
        int [][] multi = new int [2][2];

        for (int i = 0; i < 2; i++){
            for (int j = 0; j < 2; j++){
                multi [i][j] = a[i][j] * b [i][j]; 
                System.out.print(multi[i][j] + " ");
            }
            System.out.println();
        }
    }
}




