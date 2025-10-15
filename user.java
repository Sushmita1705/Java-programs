import java.util.Scanner;

public class user
{         public static void main(String[]args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your Name,Age and phone Number");
        String name = sc.nextLine();
        int age = sc.nextInt();
        long ph = sc.nextLong();
        System.out.println("Your name is:"+name); 
        System.out.println("Your age is:"+age); 
        System.out.println("Your phone number is:"+ph); 
    }
}