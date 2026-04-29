package service;

import domain.Menu;
import repository.MenuRepository;
import state.VendingMachineState;

public class AdminServiceImpl implements AdminService {

    private final MenuRepository repo;
    private final VendingMachineState state;

    public AdminServiceImpl(MenuRepository repo, VendingMachineState state) {
        this.repo = repo;
        this.state = state;
    }

    @Override
    public void updateMenu(int id, String name, int price, int stock) {
        Menu m = repo.findById(id).orElseThrow();
        m.changeInfo(name, price, stock);
    }

    @Override
    public void updatePrice(int id, int price) {
        Menu m = repo.findById(id).orElseThrow();
        m.changePrice(price);
    }

    @Override
    public void updateStock(int id, int amount) {
        Menu m = repo.findById(id).orElseThrow();
        m.addStock(amount);
    }

    @Override
    public void addMenu(String name, int price, int stock) {
        int newId = repo.findAll().size() + 1;
        repo.add(new Menu(newId, name, price, stock));
    }

    @Override
    public int getProfit() {
        return state.getProfit();
    }
}
