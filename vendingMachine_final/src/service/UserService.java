package service;

public interface UserService {
    void showMenus();
    void addMoney(int money);
    boolean buy(int menuId);
    int returnMoney();
    int getMoney();
}
