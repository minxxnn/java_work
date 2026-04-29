package view;

import service.UserService;

import java.util.Scanner;

public class UserView {

    private final Scanner sc;
    private final UserService userService;
    private final AdminView adminView;

    public UserView(Scanner sc, UserService userService, AdminView adminView) {
        this.sc = sc;
        this.userService = userService;
        this.adminView = adminView;
    }

    public void run() {
        while (true) {
            userService.showMenus();

            System.out.print("돈 입력:");
            int money = sc.nextInt();

            if (money == 1004) {
                adminView.run();
                continue;
            }

            userService.addMoney(money);

            while (true) {
                System.out.print("메뉴 선택:");
                int menu = sc.nextInt();

                userService.buy(menu);

                System.out.println("잔액: " + userService.getMoney());

                if (userService.getMoney() == 0) break;

                System.out.println("1:계속 2:추가 3:환불");
                int cmd = sc.nextInt();

                if (cmd == 2) {
                    System.out.print("추가 금액:");
                    userService.addMoney(sc.nextInt());
                } else if (cmd == 3) {
                    System.out.println("반환: " + userService.returnMoney());
                    break;
                }
            }
        }
    }
}