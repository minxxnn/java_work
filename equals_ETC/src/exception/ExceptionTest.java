package exception;

public class ExceptionTest {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        System.out.println(arr[1]);
        String s = null;
//        System.out.println(s.length());
        int result = 10 / 0;
        System.out.println(result);
    }
}