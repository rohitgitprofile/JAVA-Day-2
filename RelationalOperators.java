import java.util.Scanner;
public class RelationalOperators{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // ==, >, <, >=, <=
        int a, b, c;
        System.out.println("Enter two numbers");
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("Two numbers you enetered are " + a + " and " + b);
        System.out.println("Are two given numbers equal or not? " + (a==b));
        System.out.println("Is " + a + " greater than " + b + " " + (a>b));
        System.out.println("Is " + b + " greater than " + a + " " + (b>a));

    }
}