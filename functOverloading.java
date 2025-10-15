class funcOverloading
/*when we have same name of function and
it has many task to do that's why it is called function overloading */
{
    void show()
    {
        System.out.println("Hello i'm wasted");
    }
    void Sum(int a)
    {
        System.out.println("the sum is:"+(a+a));
    }
    public static void main(String[] args) 
    {
        funcOverloading obj=new funcOverloading();//indirectly calling class
        obj.show();
        obj.Sum(5);      
    }
}

