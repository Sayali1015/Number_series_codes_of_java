import java.util.Scanner;
class TechNumber{
 public static void main(String [] args){
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter Your Values: ");
 int num = sc.nextInt();
 int num1 = num;
 int count = 0;
 while(num!=0){
    count++;
   num = num/10;
    } 
  if(count%2==0){
       int j=1;
   for(int i=1; i<=count/2; i++){
        j=j*10;
     }    
     int fh=num1/j;
     int sh=num1%j;
     int sum=fh+sh;
     int sq=sum*sum;
     
    if(sq==num1){
      System.out.println(num1+ " is a tech number");
      }
    else{
      System.out.println(num1+ " is a not tech number");
     }
    }
   }
  }