package main;

import domain.Menu;
import repository.ListMenuRepository;
import repository.MenuRepository;
import service.AdminService;
import service.AdminServiceImpl;
import service.UserService;
import service.UserServiceImpl;
import state.VendingMachineState;
import view.AdminView;
import view.UserView;

import java.util.Scanner;

public class VendingMachine {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MenuRepository repo = new ListMenuRepository();
        VendingMachineState state = new VendingMachineState();

        // 초기 데이터
        repo.add(new Menu(1, "콜라", 500, 3));
        repo.add(new Menu(2, "사이다", 700, 4));
        repo.add(new Menu(3, "커피", 1500, 5));

        UserService userService = new UserServiceImpl(repo, state);
        AdminService adminService = new AdminServiceImpl(repo, state);

        AdminView adminView = new AdminView(sc, adminService);
        UserView userView = new UserView(sc, userService, adminView);

        userView.run();
    }
}
