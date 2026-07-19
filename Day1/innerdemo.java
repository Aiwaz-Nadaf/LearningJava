package Day1;


class A
{
    public void display()
    {
        System.out.println("This is class A");
    }
    class B
    {
        public void dis()
        {
            System.out.println("This is class B");
        }
    }
}

public class innerdemo {
    public static void main(String[] args) {
        // Create an instance of the subclass
      A obj=new A();
      obj.display();
      A.B obj1=obj.new B();
        obj1.dis();
    }
}
