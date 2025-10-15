import java.util.Scanner;

public class simpleInterest 
{
 public static void main(String[]s)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Principle, Rate and Time");
        double P = sc.nextDouble();
        double R = sc.nextDouble();
        double T = sc.nextDouble();
        double simpleInterest = P*R*T/100;
        System.out.println("SI is:"+simpleInterest); 
        
    }
    
}
