package Day1java;

abstract class car{
    public abstract void drive();
}
class bmw extends car{
    public void drive(){
        System.out.println("BMW is driving");
    }
}


public class abstractDemo {
    public static void main(String[] args) {
        // Create an instance of the subclass
        bmw obj=new bmw();
        obj.drive();
    }
}