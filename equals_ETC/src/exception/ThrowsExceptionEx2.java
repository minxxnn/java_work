package exception;

public class ThrowsExceptionEx2 {
    public static int divide(int x, int y) throws ArithmeticException{
            return x / y;
    }

    public static void validAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("나이는 0~120 사이여야 합니다.");
        }
        System.out.println("받은 나이 : " + age);
    }
    public static void main(String[] args) {
        try {
            int result = divide(10, 2);
            System.out.println(result);
            validAge(-5);
        } catch (ArithmeticException e) {
            System.out.println("엄마가 처리 함.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
