import java.util.*;
class Discount
{
    public static void main(String[]ar)
    {
       Scanner sc= new Scanner(System.in);
       System.out.println("Enter the purchase amount");
       int amt = sc.nextInt();
       double dis;
      // double dis=(amt>=20000)?20.0/100*amt:(amt>=10000)?15.0/100*amt:10.0/100*amt;
      if(amt>=20000)
      dis=20.0/100*amt;
      else if(amt>=10000)
      dis=15.0/100*amt;
      else 
      dis=10.0/100*amt;
       System.out.println("Your discount amt is:"+dis);
       System.out.println("Your payble amt is:"+(amt-dis));
    }
}
