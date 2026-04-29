package ifTest;

import java.util.Scanner;

// 금액(money)을 입력받으면, 판매가능한 상품의 목록을 출력합니다.
// 커피(coffeePrice) : 1500, 주스(juicePrice) : 1000,
// 물(waterPrice) : 500
public class VendingIf {
    public static void main(String[] args) {
        // 1. 스캐너 준비
        Scanner sc = new Scanner(System.in);
        // 2. 제품변수명과 가격을 셋팅
        int coffeePrice = 1500;
        int juicePrice = 1000;
        int waterPrice = 500;
        // 3. 돈을 입력받는다.
        System.out.println("금액을 입력하세요");
        int money = sc.nextInt();
        // 4. 비교 -> 출력
        if (money >= 1500) {
            System.out.println("커피, 주스, 물 가능");
        } else if (money >= 1000) {
            System.out.println("주스, 물 가능");
        } else if (money >= 500) {
            System.out.println("물 가능");
        } else {
            System.out.println("가능 상품 없음");
        }
        // 기본 if 문
//        System.out.println("1~10 사이의 숫자를 입력하세요.");
//        int value = sc.nextInt();
        // 삼항연산으로 짝수인지, 홀수인지 출력
//        String result = (value % 2) == 0 ? "짝수": "홀수";
//        System.out.println((value % 2) == 0 ? "짝수": "홀수");
        // if  구문
//        if ((value % 2) == 0) System.out.println("결과는 짝수");
//        else System.out.println("결과는 홀수");
        // 중복if 구문
        // 입력받은 문자가 "A","B","C","기타" 중 한가지로 출력
//        System.out.println("문자 하나를 입력하세요");
//        String charData = sc.next();
//        if (charData.equals("A")) {
//            System.out.println("A가 입력됨");
//        } else if (charData.equals("B")) {
//            System.out.println("B가 입력됨");
//        } else if (charData.equals("C")) {
//            System.out.println("C가 입력됨");
//        } else {
//            System.out.println("기타");
//        }
    }
}
