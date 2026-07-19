package Day2;

class MyException extends Exception {

    public MyException(String message) {
        super(message);
    }
}

public class ExceptionDemo {

    public static void main(String args[]) {

        int i = 18;
        int j = 18 / i;

        try {

            if (j == 1) {
                throw new MyException("Custom Exception");
            }

        } catch (MyException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(j);
    }
}