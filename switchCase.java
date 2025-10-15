import java.util.*;
class FactEven
{
    public static void main(String[]arg)
    {
     Scanner sc=new Scanner(System.in);
            System.out.println("\n choices:");
            System.out.println("A. Factorial");
            System.out.println("B. Sum of Even numbers");
            System.out.println("C. Exit");
            System.out.print("Enter your choice: ");
            char choice=sc.next().charAt(0);
            switch  (choice){
                case 'A':
                case 'a':
                   System.out.print("Enter a number: ");
                    int num = sc.nextInt();
                    long fact = 1; 
                    for (int i = 1; i <= num; i++)
                    {
                    fact *= i;
                    }
                    System.out.println("Factorial of " + num + " = " + fact);
                    sc.close();
                    break;
                case 'B':
                case 'b':
                    System.out.print("Enter first number: ");
                    int start = sc.nextInt();
                    System.out.print("Enter second number: ");
                    int end = sc.nextInt();
                    System.out.println("Even numbers between " + start + " and " + end + ":");
                      for (int i = start; i <= end; i++) {
                      if (i % 2 == 0) {
                        System.out.print(i + " ");
                      }
                    }
                    System.out.println();
                    break;
                    default:
                    System.out.println("Invalid choice! Please enter 'a' or 'b'.");
                }
                sc.close();            
}
}
