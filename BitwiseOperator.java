import java.util.Scanner;
public class BitwiseOperator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int p,q;
        System.out.println("Enter two numbers");
        p=sc.nextInt();
        q=sc.nextInt();
        System.out.println("Bitwise OR of the numbers " + p + " " + q + " is " + (p|q));
        System.out.println("Bitwise AND of the numbers " + p + " " + q + " is " + (p&q));
        System.out.println("Bitwise exclusive OR of the numbers " + p + " " + q + " is " + (p^q));
        System.out.println("Bitwise complement of the number " + p + " is " + (~p));
        System.out.println("Bitwise left shift of the number " + p + " one time is " + (p<<1));
        System.out.println("Bitwise right shift of the number " + q + " one time is " + (q>>1));
    }
}