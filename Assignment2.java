
package Exercise;

public class Assignment2 {
    public static void main (String[] args)
    {
        //in ra phép tính 1 + 2
        int a1 = 1 , a2 = 2;
        int a = a1 + a2;
        System.out.println("(1)" + a1 + " + " + a2 + " = " + a);
        
        //in ra phép tính 3.5 + 8
        float b1 = 3.5f; 
        int b2 = 8;
        float b = b1 + b2;
        System.out.println("(2)" + b1 + " + " + b2 + " = " + b);
        
        //in ra phép tính 1 / 2
        int c1 = 1; 
        float c2 = 2;
        float c = c1 / c2;
        System.out.println("(3)" + c1 + " / " + c2 + " = " + c);
        
        //in ra phép tính 4.5 + 7
        float d1 = 4.5f; 
        int d2 = 7;
        float d = d1 + d2;
        System.out.println("(4)" + d1 + " + " + d2 + " = " + d);
        
        //in ra phép tính 4 * 5 + 1
        int e1 = 4; 
        int e2 = 5;
        int e3 = 1;
        int e = e1 * e2 + e3;
        System.out.println("(5)" + e1 + " * " + e2 + " + " + e3 + " = " + e);
        
        //in ra phép tính 20 / 3 + 2 - 7
        float f1 = 20; 
        float f2 = 3;
        float f3 = 2;
        float f4 = 7;
        float f = f1 / f2 + f3 - f4;
        System.out.println("(6)" + f1 + " / " + f2 + " + " + f3 + " - " + f4 + " = " + f);
        
        // toán tử tăng, toán tử giảm
        int x = 1;
        int y = x + ++x - x-- - x++ + x - x--;
        System.out.println("Exercise 21: y = " + y + " | x = " + x);
        
        
        int z = x - x-- - x++ + --x - x + x-- + x;
        System.out.println("Exercise 22: z = " + z + " | x = " + x);
    }
    
    
}
