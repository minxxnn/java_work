package switchTest;

import java.util.Scanner;

// switch -> if 구문을 펼쳐 놓은 문법
// 입력되는 값에 따라서 분기 이루어 짐.
// grade 를 입력받아요...
// C : 일반고객
// VIP : VIP 고객
// VVIP : VVIP 고객
// 위 내용 제외 : 신규고객
public class SwitchEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("고객의 등급을 입력하세요");
        String grade = sc.next();
        switch (grade) {
            case "C":
                System.out.println("일반고객");
                break;
            case "VIP":
                System.out.println("VIP 고객");
                break;
            case "VVIP":
                System.out.println("VVIP 고객");
                break;
            default:
                System.out.println("신규고객");
        }
    }
}
