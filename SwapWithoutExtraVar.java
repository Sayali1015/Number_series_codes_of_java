// class SwapWithoutExtraVar {
//     public static void main(String[] args) {
//         int a = 10;
//         int b = 20;
//         System.out.println("Before Swapping");
//         System.out.println("a is " + a);
//         System.out.println("a is " + b);

//          a= a+b; // 30
//          b =a-b; // 10
//          a = a-b; //20
//         System.out.println("After Swapping");
//         System.out.println("a is " + a);
//         System.out.println("a is " + b);

//     }
    
// }



class SwapWithoutExtraVar{
    public static void main(String[] args) {
        int a = 1000;
        int b = 2000;

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println(" a= " + a+ " b= "+ b);
    }
}
