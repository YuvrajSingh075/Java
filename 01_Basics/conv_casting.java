import java.util.*;
public class conv_casting{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        // type Conversion --
        // int a = 25;
        // long b = a;

        // long a = 25; 
        // int b = a; // this can't possible version should be in compatiable;
        // System.out.println(b);

        // Type Casting--
        float num = 27.9999f;
        int conv = (int) num;
        System.out.println(num);
        System.out.println(conv);

        //Type Promotion Expression--
        // char a = 'a';
        // char b = 'b';
        // System.out.println((int)(a));
        // System.out.println((int)(b));
        // System.out.println(a);
        // System.out.println(a-b);

        // short a = 25;
        // byte b = 5;
        // char c = 'c';
        // byte bt = (byte) (a+b+c);
        // System.out.print(bt);

        int a = 10;
        float b = 20.25f;
        long c = 25;
        double d = 30;
        double ans = a+b+c+d;
        System.out.print(ans);

    }    
}    