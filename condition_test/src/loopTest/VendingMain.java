package loopTest;

import java.util.Scanner;

public class VendingMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("==========");
            System.out.println("메뉴를 선택하세요");
            System.out.println("1. 음료 구매");
            System.out.println("2. 잔액 확인");
            System.out.println("3. 잔돈 반환");
            System.out.println("4. 종료");
            System.out.println("==========");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 :
                    System.out.println("음료구매 서비스");
                    break;
                case 2:
                    System.out.println("잔액확인 서비스");
                    break;
                case 3:
                    System.out.println("잔돈반환 서비스");
                    break;
                case 4:
                    System.out.println("이용해 주셔서 감사합니다.");
                    return;  // main 함수 종료
                default:
                    System.out.println("잘 못 선택했어요");
            }
        }
    }
}
