import java.util.Scanner;

 class Fibrange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter start of range: ");
        int start = sc.nextInt();
        System.out.print("Enter end of range: ");
        int end = sc.nextInt();

        int a=0;
        int b=1;

     for(int i=start; i <= end; i++){
        if(a>=start && a<=end){
          System.out.print(a+ " ");
        }
        int sum = a+b;
         a=b;
         b=sum;
      }
    }
}