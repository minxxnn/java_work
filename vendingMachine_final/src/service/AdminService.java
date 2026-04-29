package service;

public interface AdminService {
    void updateMenu(int id, String name, int price, int stock);
    void updatePrice(int id, int price);
    void updateStock(int id, int amount);
    void addMenu(String name, int price, int stock);
    int getProfit();
}
