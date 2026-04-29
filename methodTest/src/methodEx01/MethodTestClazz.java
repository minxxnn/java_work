package methodEx01;

import java.time.LocalDate;
import java.util.Scanner;

public class MethodTestClazz {
    public static void main(String[] args) {
        // 함수 만드는 순서(함수이름 -> 리턴 -> 매개변수)
        // 어떤 기능을 만들까?
        // 1. 안녕하세요.. 출력
        printHello();
        System.out.println("printHello() 실행함.");
        // 2. 현재의 연도를 받아오는 메서드
        int year = getYear();
        System.out.println("현재 연도는 :  " + year);
        // 3. 전달하는 이름을 받아서 출력
        String name = "김형민";
        printName(name);
        // 4. 두 수를 전달해서 합을 구한 후 결과를 리턴 받아서 출력
        // 함수의 이름은 : add(a, b)
        Scanner sc = new Scanner(System.in);
        System.out.println("첫 번째 수를 입력하세요");
        int a = sc.nextInt();
        System.out.println("두 번째 수를 입력하세요");
        int b = sc.nextInt();
//        int sum = add(a, b);
        System.out.println("두 수의 합계는 : " + add(a,b));
    }

    private static int add(int a, int b) {
        return a + b;
    }

    private static void printName(String name) {
        System.out.println("나의 이름은 : " + name);
    }


    // 모든 프로젝트에서 사용가능하고
    // 돌려받는 값은 타입은 정수
    // 실행할 때 필요한 매개변수는 없다.
    public static int getYear() {
        // 현재 날짜에서 년도를 추출해서 리턴 기능 구현
        // 자동으로 리턴타입 생성 단축키 : ctrl + alt + v
        int currentYear = LocalDate.now().getYear();
        return currentYear;
    }

    private static void printHello() {
        System.out.println("안녕하세요");
        subHello();
        System.out.println("subHello() 실행하고 옴");
    }

    private static void subHello() {
        System.out.println("여기는 subHello()");
    }
}
