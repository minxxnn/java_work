package objectArray;
// 퀴즈 풀이를 위한 메서드
public class EtcUtil {
    public static void main(String[] args) {
        // 난수를 생성하는 메서드 0.0 <= 값 < 1
        double r = Math.random();
        System.out.println(r);
        // 1~10 사이의 난수를 생성
        int result = (int)(r*6) + 1;
        System.out.println(result);
    }
}
