package forTest;

import java.util.Scanner;

// 단 수를 입력받아서 해당 단의 구구단을 출력
public class ChoiceGugudan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("출력할 단 수를 입력하세요");
        int dan = sc.nextInt();
        for(int i=1; i <=9; i++){
            System.out.println(dan + " * " + i + " = " + (i*dan));
        }
    }
}
