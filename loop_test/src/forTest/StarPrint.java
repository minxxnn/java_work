package forTest;

import java.util.Scanner;

// *
// **
// ***
// ****
// *****
// 별의 갯수 n을 입력받아서 위와 같이 출력
public class StarPrint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("출력할 별의 수를 입력하세요");
        int num = sc.nextInt();
        // 별 찍는 회전 수 : i

        for(int i = 1; i <= num; i++){
            String star = "*".repeat(i);
            //for(int j = 1; j <= i; j++){
            //    star = star + "*";
            //}
            System.out.println(star);
        }
    }
}
