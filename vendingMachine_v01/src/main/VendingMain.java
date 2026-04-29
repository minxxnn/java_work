package main;

import java.util.Arrays;
import java.util.Scanner;

public class VendingMain {
    // 우리 프로젝트에서 사용할 제품의 총 수를 고정 : 5개
    public static final int Count = 5;
    // 제품, 가격, 재고를 저장할 공통 스태틱 배열변수 3개를 선언
    public static String[] product = new String[Count];
    public static int[] price = new int[Count];
    public static int[] stock = new int[Count];
    // 제품별 판매금액을 누계하기 위한 배열
    public static int[] sales = new int[Count];

    // 사용자가 넣은 돈을 저장할 전역변수
    public static int money = 0;

    // 사용자 및 관리자 입력 용 스캐너 설정
    public static Scanner sc = new Scanner(System.in);

    // 처음 실행인지 확인용 플래그 선언 - 상태관리용 변수
    public static boolean isFirst = true;

    public static void main(String[] args) {
        // 상품초기화 메서드 호출
        initialize();
        // 제품명 출력확인
//        for (String p : product) {
//            System.out.println(p);
//        }
        // 사용자 메뉴 보여주기
        userMenu();
    }

    private static void printLine() {
        System.out.println("========================================");
    }

    private static void userMenu() {
        while (true) {
            // 판매정보 얻어오기
            getInfo();

            // isFirst가 true 이면
            if(isFirst){
                // isFirst 값을 false 바꾼다.
                isFirst = false;
                System.out.println("돈을 넣어주세요 : ");
                int choice = sc.nextInt();
                // 1004면 관리자 메뉴 보여주기, 그렇지 않으면 메뉴선택 하기
                if (choice == 1004) {
                    // 관리자 페이지
                    admin();
                } else {
                    // 입력 받은 금액을 money 전역변수에 합해 준다.
                    money = money + choice;
                    // 메뉴 선택 화면
                    menuSelect();
                }
            } else {
                menuSelect();
            }
        }
    }

    private static void menuSelect() {
        System.out.println("메뉴 입력 : ");
        int number = sc.nextInt();
        // 재고가 충분한지 확인
        if (stock[number - 1] == 0) {
            System.out.println("재고가 없습니다. 다른 메뉴를 선택해 주세요.");
        } else if (price[number - 1] <= money) {
            // 돈이 제품가격보다 많으면 구매 완료
            System.out.println(product[number-1] + "이(가) 나왔다!");
            // 잔액 출력
            money = money - price[number - 1];
            System.out.println("잔액 : " + money);

            // 재고에서 하나 배주기
            stock[number - 1] --;

            // 판매금액 누적하기
            sales[number - 1] = sales[number - 1] + price[number - 1];

            // 1:계속구매하기 2:금액추가하기 3:잔돈반환하기
            // 위 메뉴 보여주기
            userSubMenu();
        } else {
            // 재고 존재하고, 잔액 부족 경우
            System.out.println("잔액이 부족합니다.");
            System.out.println("잔액 : " + money);
            // 잔액 부족 메시지 보여주고, 위 메뉴 보여주기
            userSubMenu();
        }
    }
    // 사용자 서브 메뉴
    private static void userSubMenu(){
        while (true){
            System.out.println("1:계속구매하기 2:금액추가하기 3:잔돈반환하기");
            int number = sc.nextInt();
            switch (number){
                case 1:
                    return;
                case 2:
                    System.out.println("현재 잔액은 " + money + "입니다.");
                    System.out.println("추가할 금액을 입력하세요");
                    int addMoney = sc.nextInt();
                    money = money + addMoney;
                    System.out.println("현재 잔액은 " + money + "입니다.");
                    return;
                case 3:
                    // 거스름 돈 돌려주고, 맨 처음으로 돌아가기
                    System.out.println("거스름 돈 " + money + "원이 반환됩니다.");
                    // 사용자 금액을 0 으로 처리
                    money = 0;
                    System.out.println("감사합니다! 다음에 또 이용해 주세요!");
                    // 맨 처음 환경으로 돌아가기
                    isFirst = true;
                    return;
                default:
                    System.out.println("잘 못 입력했습니다. 다시 선택해 주세요");
            }
        }
    }

    private static void admin() {
        while (true){
            System.out.println("관리자 페이지입니다.");
            System.out.println("1:메뉴변경 2:가격변경 3:재고추가 4:메뉴추가 5:수익확인(종료는 -1)");
            int choice = sc.nextInt();
            switch (choice){
                case 1:
                    // 메뉴변경
                    updateMenu();
                    break;
                case 2:
                    // 가격변경
                    updatePrice();
                    break;
                case 3:
                    // 재고추가
                    updateStock();
                    break;
                case 4:
                    // 메뉴추가
                    addMenu();
                    break;
                case 5:
                    confirmBenefit();
                    // 수익확인
                    break;
                case -1:
                    // 종료 - 메인메뉴
                    return;
                default:
                    System.out.println("잘 못 눌렀습니다. 다시 선택해 주세요");
            }
        }
    }

    private static void confirmBenefit() {
        // 수익 확인
        // 수익계산 후 출력
        int total = 0;
        for (int i = 0; i < sales.length; i++) {
            total = total + sales[i];
        }
        //System.out.println("현재까지의 수익은 " + total + "입니다.");
        // 스트림을 이용해서 합계 계산하기
        System.out.println("현재까지의 수익은 " + Arrays.stream(sales).sum() + "입니다.");
    }

    private static void addMenu() {
        // 메뉴 추가
        System.out.println("메뉴 추가");
        // 1. 추가할 장소가 있는지 확인
        int insertIndex = getMenuCount();
        if (insertIndex < Count) {
            // 2. 자리가 있으면 추가
            System.out.println("추가할 메뉴의 이름을 입력하세요");
            product[insertIndex] = sc.next();
            System.out.println(product[insertIndex] + " 메뉴의 가격을 입력하세요");
            price[insertIndex] = sc.nextInt();
            System.out.println(product[insertIndex] + "의 재고는 몇 개 입니까");
            stock[insertIndex] = sc.nextInt();
            System.out.println("메뉴 추가가 완료되었습니다.");
            getInfo();
        } else {
            // 3. 자리없으면 불가 메시지 전송
            System.out.println("더 이상 메뉴가 들어갈 자리가 없습니다.");
        }
    }

    private static void updateStock() {
        // 재고 수정
        getInfo();
        System.out.println("재고를 추가하실 메뉴의 번호를 입력하세요(1~" + getMenuCount() + ") : ");
        int choice = sc.nextInt();
        System.out.println(product[choice-1] + "를 몇 개 추가하시겠습니까?");
        stock[choice - 1] = stock[choice - 1] + sc.nextInt();
        System.out.println("재고 추가가 완료 되었습니다.");
        getInfo();
    }

    private static void updatePrice() {
        // 가격 수정
        getInfo();
        System.out.println("가격을 변경하실 메뉴의 번호를 입력하세요(1~" + getMenuCount() + ") : ");
        int choice = sc.nextInt();
        System.out.println(product[choice-1] + "의 가격을 얼마로 바꾸시겠습니까?");
        price[choice - 1] = sc.nextInt();
        System.out.println("가격 변경이 완료 되었습니다.");
        getInfo();
    }

    private static void updateMenu() {
        // 메뉴 수정
        // 현재 메뉴구성 화면에 보여줌
        getInfo();
        // 메뉴의 갯수 확인하기
//        int menuCount = getMenuCount();
        System.out.println("변경하실 메뉴의 번호를 입력하세요.(1~" + getMenuCount() +")");
        int choice = sc.nextInt();
        // 변경할 값 받아서 바로 변경하기
        System.out.println(product[choice-1] + "을 무엇으로 바꿀까요?");
        product[choice - 1] = sc.next();
        System.out.println(product[choice-1] + "의 가격은 얼마입니까?");
        price[choice - 1] = sc.nextInt();
        System.out.println(product[choice-1] + "의 재고를 몇 개 등록 하시겠습니까?");
        stock[choice - 1] = stock[choice - 1] + sc.nextInt();
        System.out.println("메뉴 변경이 완료되었습니다.");
        // 변경 결과 확인하기
        getInfo();
    }

    private static int getMenuCount() {
        int menuCount = 0;
        for (int i = 0; i < product.length; i++) {
            if (product[i] != null) {
                menuCount++;
            }
        }
        return menuCount;
    }

    public static void getInfo() {
        printLine();
        System.out.println("자판기입니다.(번호:상품(가격)-재고)");
        // 1:콜라(500W)-3개  2:사이다(700W)-3개  3:커피(1500W)-3개
        // 3개의 배열을 순회하면서, 제품명이 비어있지 않으면
        // 출력할 문자열을 만들어서 for loop 이후에 출력한다.
        String menu = "";
        for (int i = 0; i < product.length; i++) {
            if (product[i] != null) {
                String productInfo = (i + 1) + ":" + product[i] + "(" + price[i] + "W)-" + stock[i] + "개  ";
                menu = menu + productInfo;
            }
        }
        System.out.println(menu);
        // 마무리 줄 긋기
        printLine();
    }

    // 자판기 상품을 초기화 하는 메서드
    public static void initialize() {
        product[0] = "콜라";
        price[0] = 500;
        stock[0] = 3;
        product[1] = "사이다";
        price[1] = 700;
        stock[1] = 3;
        product[2] = "커피";
        price[2] = 1500;
        stock[2] = 3;
    }
}
