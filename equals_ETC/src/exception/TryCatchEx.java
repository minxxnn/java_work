package exception;

public class TryCatchEx {
    public static void main(String[] args) {
        // 산술연산 오류 : 0으로 나누기
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("0으로 못 나눔");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("무조건 실행 됨.");
        }
    }
}
