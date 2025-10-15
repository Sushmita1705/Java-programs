import java.util.*;
class ReverseArr 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter the elements of array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("the reversed array is:");
        for(int i=n-1;i>=0;i--)
        {
            System.out.println(arr[i]);
        }
        sc.close();

    }
}