// class Swap
// {
//     public static void main (String [] args){
//         int a = 10;
//         int b = 20;

//         System.out.println("Before Swapping");
//         System.out.println("a is " + a);
//         System.out.println("b is " + b);

//         //logic
//             int temp = a ;
//             a=b;
//             b=temp;

//         System.out.println("After Swapping");
//         System.out.println("a is "+ a);
//         System.out.println("b is " + b);
//     }
// }

class Swap{
    public static void main(String[] args) {
        int a = 100;
        int b = 200;
        int temp;

        //logic
        temp = a;
        a = b;
        b = temp;

        System.out.println("a= " + a + " b= " + b);
    }
}