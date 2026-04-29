package main;

import vo.Cupang;
import vo.Newjeans;

public class CoupangMain {
    public static void main(String[] args) {
        Cupang cupang = new Cupang();
        Newjeans newjeans = new Newjeans(cupang);
        newjeans.selectMenu("피자");
    }
}
