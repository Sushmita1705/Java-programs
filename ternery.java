import java.util.*;
class ternery
{
    public static void main(String[]ar)
    {
       Scanner sc= new Scanner(System.in);
       System.out.println("Enter your age");
       int age = sc.nextInt();
       String st=(age>=18)?"Eligible to vote":"Not Eligible to vote";
       System.out.println(st);
    }
}
