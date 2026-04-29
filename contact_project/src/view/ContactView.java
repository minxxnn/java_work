package view;

import service.ContactService;

import java.util.Scanner;

public class ContactView {
    private final Scanner sc;
    private final ContactService service;

    public ContactView(Scanner sc, ContactService service) {
        this.sc = sc;
        this.service = service;
    }

    public void run(){
        while (true){
            System.out.println("1.추가  2.목록  3.수정  4.삭제  -1:종료");
            int cmd = sc.nextInt();
            switch (cmd){
                case -1 :
                    return;
                case 1:
                    create();
                    break;
                case 2:
                    readAll();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    delete();
                    break;
                default:
                    System.out.println("잘 못 입력 함.");
            }
        }
    }

    // 서비스에게 위임...
    private void readAll() {
        System.out.println("Read All");
        service.readAll();
    }

    private void create(){
        System.out.println("Create");
        service.create("","");
    }
    private void update(){
        System.out.println("Update");
        service.update(0, "","");
    }
    private void delete(){
        System.out.println("Delete");
        service.delete(0);
    }
}
