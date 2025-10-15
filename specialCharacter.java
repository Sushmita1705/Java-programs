import java.util.*;
class Character
{
    public static void main(String[]args)
    {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter any character ,number or special character");
       char ch = sc.next().charAt(0);
      if((ch>='a' && ch<='z') || (ch>='A' && ch>='Z'))
      System.out.println("It is An alphabet:");
      else if(ch>='0' && ch<='9')
      System.out.println("it is a digit:");
      else 
      System.out.println("It is a special character:");
       
    }
}

