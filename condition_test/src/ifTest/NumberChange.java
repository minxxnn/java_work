package ifTest;

import java.util.Scanner;

// 두 수를 순서대로 입력받습니다.
// 변수명은 first, second
// 처음 입력받은 두 수를 출력
// 입력 : first = 5, second = 10
// 출력 : first = 5, second = 10
// first가 second 보다 크면...
// 두 변수의 값을 교환한 후 다시 결과를 출력
// 입력 : first = 10, second = 5
// 출력 : first = 5, second = 10
public class NumberChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("첫 번째 수 입력");
        int first = sc.nextInt();
        System.out.println("두 번째 수 입력");
        int second = sc.nextInt();
        // 첫번째 입력 받은 두 수 출력
        System.out.println("first :  " + first + ", second : " + second);
        // 두 수를 비교해서 first > second : 두 수를 교환
        if (first > second) {
            // 교환
            int temp = first;
            first = second;
            second = temp;
        }
        System.out.println("first :  " + first + ", second : " + second);
    }
}
