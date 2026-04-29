package main;

import view.ContactView;
import vo.Contact;

import java.util.ArrayList;
import java.util.List;

public class Main {
    // 주소록 저장할 리스트 변수
    public static List<Contact> contactList = new ArrayList<>();

    // id를 자동 증가할 변수
    public static int nextId = 1;

    public static void main(String[] args) {
        // ContactView 생성하기
        ContactView contactView = new ContactView();
        contactView.run();
    }
}
