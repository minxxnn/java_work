package switchTest;

import java.util.Scanner;

public class SwitchVer14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("메뉴 번호를 선택하세요");
        int num = sc.nextInt();
        String result =  switch (num) {
            case 1 -> "커피";
            case 2 -> "주스";
            default -> "없음";
        };
        System.out.println("결과 : " + result);
    }
}
