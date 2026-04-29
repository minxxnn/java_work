package main;

import vo.Idol;
import vo.Member;

public class IdolMain {
    public static void main(String[] args) {
        Idol idol = new Idol("IVE", "장원영", 20, "센터");
        System.out.println(idol.toString());
        idol.sing("안유진");
        String result = idol.dance("안유진");
        System.out.println(result);

        Member member = new Member("아이브", "이서", 19, "보컬");
        member.sing("이서");
        member.sleep();
    }
}
