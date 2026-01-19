import java.util.Scanner;
class AreaRectangle {
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
		
        System.out.println("Enter the length of Rectangle :");
        double length=scan.nextDouble();
		
        System.out.println("Enter the width of Rectangle :");
        double width=scan.nextDouble();
		
        double res = areaOfRect(length,width);
        System.out.println("the area of Rectangle is :" + res);
    }

public static double areaOfRect(double length, double width) // formal arguments madhe values dele ahe , double length madhe length store honar ani double width madhe width store honar this is a static method 
{
    return length*width;
    
}
    }
    

