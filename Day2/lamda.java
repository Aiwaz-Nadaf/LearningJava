package Day2;

interface  lamdademo {
    void show();
}
public class lamda
{
    public static void main(String args[])
    {
        lamdademo obj= () ->
        {
            System.out.println("This is lamda expression");
        };
        obj.show();
    }
}