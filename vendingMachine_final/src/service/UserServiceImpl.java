package service;

import domain.Menu;
import repository.MenuRepository;
import state.VendingMachineState;

public class UserServiceImpl implements UserService {

    private final MenuRepository repo;
    private final VendingMachineState state;

    public UserServiceImpl(MenuRepository repo, VendingMachineState state) {
        this.repo = repo;
        this.state = state;
    }

    @Override
    public void showMenus() {
        System.out.println("자판기입니다.");
        for (Menu m : repo.findAll()) {
            System.out.println(m);
        }
    }

    @Override
    public void addMoney(int money) {
        state.addMoney(money);
        System.out.println("잔액: " + state.getMoney());
    }

    @Override
    public boolean buy(int menuId) {
        Menu m = repo.findById(menuId).orElse(null);

        if (m == null) {
            System.out.println("잘못된 메뉴입니다.");
            return false;
        }

        if (state.getMoney() < m.getPrice()) {
            System.out.println("잔액 부족!");
            return false;
        }

        if (!m.hasStock()) {
            System.out.println("재고 없음!");
            return false;
        }

        state.deductMoney(m.getPrice());
        state.addProfit(m.getPrice());
        m.decreaseStock();

        System.out.println(m.getName() + " 나왔습니다!");
        return true;
    }

    @Override
    public int returnMoney() {
        int money = state.getMoney();
        state.resetMoney();
        return money;
    }

    @Override
    public int getMoney() {
        return state.getMoney();
    }
}
