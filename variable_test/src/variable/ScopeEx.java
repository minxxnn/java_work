package variable;

public class ScopeEx {
    public static void main(String[] args) {
        int x = 10;  // x는 main 호출 시 스택에 생성
        if (x > 5) {
            int y = 20;
            System.out.println("블록 안 x = " + x);
            System.out.println("블록 안 y = " + y);
            x = x + 5;
        }
        System.out.println("블록 밖 x = " + x);
//        System.out.println("블록 안 y = " + y);
    }
}
