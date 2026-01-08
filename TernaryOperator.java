import java.util.Scanner;
public class TernaryOperator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Enter an integer");
        num = sc.nextInt();
        //Ternary Operator
        String result;
        result = (num%2==0) ? "even" : "odd";
      System.out.println(result);
    }
}