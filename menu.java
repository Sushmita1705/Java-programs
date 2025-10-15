/*WAP using switch case to accept the choice from user and do the following:
 1. Accept a number and check if it is divisible by 2,3,5 or not;
 2. Accept three numbers and display the greatest among them.
 display an appropriate message in case of wrong input. 
 */
import java.util.*;
class Menu 
{
    public static void main(String[]args)
    {
     Scanner sc=new Scanner(System.in);
            System.out.println("\nMenu:");
            System.out.println("1. Check divisibility by 2, 3, or 5");
            System.out.println("2. Find the greatest of three numbers");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter a number:");
                    int num=sc.nextInt();
                    if(num%2==0 || num%3==0 || num%5==0){
                        System.out.println(num+" is divisible by 2,3 and 5");
                    }
                    else{
                        System.out.println(num+ " is not divisible by 2,3 and 5");
                    }
                    break;
                case 2:
                    System.out.println("Enter three number:");
                    int a=sc.nextInt();
                    int b=sc.nextInt();
                    int c=sc.nextInt();
                    if(a>b && a>c ){
                        System.out.println(a+" is greater");
                    }
                    else if(b>a && b>c){
                        System.out.println(b+ " is greater");
                    }
                    else{
                        System.out.println(c+ " is greater");
                    }
                    break;    
                    default:System.out.println("invalid input:");
            }
            
}
}