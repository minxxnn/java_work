package forTest;
// 1부터 10까 합계 계산 후 출력
public class ForSumTest {
    public static void main(String[] args) {
        // 누적할 변수 선언
        int sum = 0;
        for(int i = 1; i <= 10; i++){
            //sum = sum + i;
            sum += i;
        }
        System.out.println("sum = " + sum);
    }
}
