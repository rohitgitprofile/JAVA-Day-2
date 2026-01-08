import java.util.Scanner;
public class NestedIfElse{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        int a;
        System.out.println("Enter an age");
        a=sc.nextInt();
        if (a<=18){
            if(a<=10){
                System.out.println("Person is a child");
            }
            else{
                System.out.println("Person is a teenager");
            }
        }
        else{
            System.out.println("Person is an adult");
        }
    }
}