package view;

import service.AdminService;

import java.util.Scanner;

public class AdminView {

    private final Scanner sc;
    private final AdminService adminService;

    public AdminView(Scanner sc, AdminService adminService) {
        this.sc = sc;
        this.adminService = adminService;
    }

    public void run() {
        while (true) {
            System.out.println("1:메뉴수정 2:가격 3:재고 4:추가 5:수익 -1:종료");

            int cmd = sc.nextInt();

            switch (cmd) {
                case -1 -> { return; }
                case 1  -> updateMenu();
                case 2  -> updatePrice();
                case 3  -> updateStock();
                case 4  -> addMenu();
                case 5  -> System.out.println("수익: " + adminService.getProfit());
            }
        }
    }

    private void updateMenu() {
        System.out.print("id:"); int id = sc.nextInt();
        System.out.print("이름:"); String name = sc.next();
        System.out.print("가격:"); int price = sc.nextInt();
        System.out.print("재고:"); int stock = sc.nextInt();
        adminService.updateMenu(id, name, price, stock);
    }

    private void updatePrice() {
        System.out.print("id:"); int id = sc.nextInt();
        System.out.print("가격:"); int price = sc.nextInt();
        adminService.updatePrice(id, price);
    }

    private void updateStock() {
        System.out.print("id:"); int id = sc.nextInt();
        System.out.print("추가:"); int amount = sc.nextInt();
        adminService.updateStock(id, amount);
    }

    private void addMenu() {
        System.out.print("이름:"); String name = sc.next();
        System.out.print("가격:"); int price = sc.nextInt();
        System.out.print("재고:"); int stock = sc.nextInt();
        adminService.addMenu(name, price, stock);
    }
}