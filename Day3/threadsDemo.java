package Day3;


class A extends Thread
{
    public void run()
    {
        for(int i=0;i<100;i++)
        {
            System.out.println("hello");
        }
    }
}
class B extends Thread
{
    public void run()
    {
        for(int i=0;i<100;i++)
        {
            System.out.println("hey");
        }
    }
}
public class threadsDemo {
    public static void main(String args[])
    {
        A obj1=new A();
        B obj2=new B();
        obj1.start();
        obj2.start();
    }
}
