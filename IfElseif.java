import java.util.Scanner;
public class IfElseif{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a;
        System.out.println("Enter age");
        a=sc.nextInt();
        if(a<18){
            System.out.println("Person is a child");
        }
        else if(a>18 && a<=60){
            System.out.println("Person is adult");
        }
        else if(a>60 && a<=80){
            System.out.println("Person is senior citizen");
        }
        else{
            System.out.println("Person is super cenior citizen");
        }
    }
}