package objectArray;

import java.util.Arrays;
import java.util.Scanner;

public class SplitTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("주민번호를 입력하세요( - 는 빼고..)");
        // 입력을 받을 문자열 배열을 선언
        String[] strJumin = sc.next().split("");
        System.out.println(Arrays.toString(strJumin));
        int first = Integer.parseInt(strJumin[0]);
    }
}
