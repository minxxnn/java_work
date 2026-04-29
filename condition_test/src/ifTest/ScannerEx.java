package ifTest;

import java.util.Scanner;

public class ScannerEx {
    public static void main(String[] args) {
        // 콘솔에서 사용자 키보드 값을 입력받는 기계
        Scanner sc = new Scanner(System.in);
        System.out.println("이름을 입력하세요");
        // 스캐너를 통해 입력받은 이름을 저장할 변수 선언
        String name = sc.next();
        System.out.println("이름은 : " + name + "입니다.");
        System.out.println("나이를 입력하세요.");
        int age = sc.nextInt();
        System.out.println("나이는 : " + age + "입니다.");
        System.out.println("키를 입력하세요. 예> 170.3");
        double height = sc.nextDouble();
        System.out.println("키는 " + height + "cm 입니다.");
    }
}
