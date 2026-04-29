package overloadingTest;

import java.util.Scanner;

public class OverloadingEx {
    public static String myName = "장원영";

    public static void printLine() {
        System.out.println("=====================");
    }

    // 공통메서드 이름 : printMessage
    // 1. 그냥 "안녕!" 출력
    public void printMessage() {
        System.out.println("안녕!");
    }

    // 2. 이름 : 머시기 => 리턴받아 출력
    public String printMessage(String name) {
        return "이름 : " + name;
    }

    // 3. 이름, 나이 => 이름 : 머시기, 나이 : 몇살
    public void printMessage(String name, int age) {
        System.out.println("이름 : " + name + ", age : " + age);
    }
    // 4. 이름, 나이, 키 => 세개 출력하기
    public void printMessage(String name, int age, double height) {
        System.out.println("이름 : " + name + ", age : " + age + ", height : " + height);
    }
}
