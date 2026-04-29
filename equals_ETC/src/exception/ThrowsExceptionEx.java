package exception;

public class ThrowsExceptionEx {
    public static int divide(int x, int y) {
        try {
            return x / y;
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
            return 0;
    }
    public static void main(String[] args) {
            int result = divide(10, 0);
            System.out.println(result);
    }
}
