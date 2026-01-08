import java.util.Scanner;
public class ArithmeticOperators{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a, b, c;
        // +, -, *, %, /, ++, --
        System.out.println("Enter two numbers");
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("Two numbers you enetered are " + a + " and " + b);
        c=a+b;
        System.out.println("Addition of the given nummbers is " + c);
        c=a-b;
        System.out.println("Subtraction of the given numbers is " + c);
        c=a*b;
        System.out.println("Mutliplication of the given numbers is " + c);
        float d = (float)a/b;
        System.out.println("Division of the given numbers is " + d);
        c=a%b;
        System.out.println("Modulous of the given numbers is " + c);
        System.out.println("Increment of number " + a + " is " + ++a);
        System.out.println("Decrement of number " + b + " is " + --b);
    }
}