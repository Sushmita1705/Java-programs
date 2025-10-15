import java.util.*;
class sum 
{
    public static void main(String[] args) 
    
    {
       int sum= 0;
       Scanner sc = new Scanner(System.in);
       System.out.println("enter five number");
       int a[] = new int[5];
       for (int i=0;i<5;i++)
       {
        a[i]=sc.nextInt();
       }
       for(int i=0;i<5;i++)
       {
        sum = sum + a [i];
       }
       System.out.println("the sum is"+sum);
       System.out.println("the average is"+(sum/5.0));
    }
}
