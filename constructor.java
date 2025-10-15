class constructorDemo
{
    int a,b,c;
    String name;
    constructorDemo() 
    {
        System.out.println("hello I'm a default constructor");
    }    
    constructorDemo(int p,int q,int r, String nm)//parameterized constructor
    {
        a=p;
        b=q;
        c=r;
        name= nm;
    }
    void sum()
    {
        System.out.println("the sum is:"+(a+b+c));
    }
    void show()
    {
        System.out.println("My name is:"+name);
    }
    public static void main(String[] args) 
    {
        constructorDemo obj=new constructorDemo(10,20,30,"Sushmita");//indirectly calling class
        constructorDemo obj2=new constructorDemo(40,50,60,"Hihi");//indirectly calling class
        obj.sum();
        obj.show();
        obj2.sum();
        obj2.show();
    }
}
