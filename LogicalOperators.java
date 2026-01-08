import java.util.Scanner;
public class LogicalOperators{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two three numbers");
        // &&, ||, !
        int a,b,c;
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        System.out.println("Are all the numbers same? " + (a==b && b==c));
        System.out.println("Are any two of the numbers same? " + (a==b || b==c || a==c));
        System.out.println("Are " + a + " and " + b + " equal (answer using logical not{opposites the answer})? " + (!(a==b)));
    }
}