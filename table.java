import java.util.*;
class Table 
{
    public static void main(String[]l)
    {
     Scanner sc=new Scanner(System.in);
            System.out.println("Enter a number");
            int num=sc.nextInt();
            System.out.println("The table of "+num+" is:");
            for(int i=1;i<=10;i++)
            {
                System.out.println(num+"x"+i+"="+(num*i));
            }
    }
}
