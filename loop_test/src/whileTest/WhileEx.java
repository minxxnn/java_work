package whileTest;
// 1부터 10까지 누적하는 과정
public class WhileEx {
    public static void main(String[] args) {
        // 누적변수 선언
        int sum = 0;
        // 증분변수 선언
        int i = 1;
        // while loop
        while(i <= 10){
            sum = sum + i;
            i = i + 1;
        }
        // 출력
        System.out.println("sum = " + sum);
    }
}
