import java.util.Scanner;

class DisariumNo {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int choice;
        do 
        {
            System.out.println("Enter a number");
            int num = sc.nextInt();
            int real = num;
            int sum = 0;
            int lenght = 0;
            while (num > 0) 
            {
                num /= 10;
                lenght++;
            }
            num = real;
            while (num > 0) 
            {
                int digit = num % 10;
                sum += (int) Math.pow(digit, lenght);
                num /= 10;
                lenght--;
            }
            if (sum == real) 
            {
                System.out.println(real + " is a Disarium number.");
            } 
            else 
            {
                System.out.println(real + " is NOT a Disarium number.");
            }
            System.out.println("Do you want to continue? (1 for yes, 0 for no)");
            choice = sc.nextInt();
        } 
        while (choice == 1);
        sc.close();
    }
}

