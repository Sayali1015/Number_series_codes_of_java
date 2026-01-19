import java.util.Scanner;

 class PerfectSquare{
 public static void main(String [] args){
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter your Integer");
 int num = sc.nextInt();
 int sqrt =0;
 int res=0;
  for(int i = 1; i*i <=num; i++){
   if(i * i == num){
    sqrt = i;
    res = i*i;
    break;    
   }
  }
 if(num==res){
   System.out.println(num+ " is a perfect square of " +sqrt);
  }
 else{
   System.out.println(num+ " is  not a perfect square of " +sqrt);
  }
 }
}