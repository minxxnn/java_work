package repository;

import domain.Menu;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ListMenuRepository implements MenuRepository {

    private final List<Menu> menus = new ArrayList<>();

    @Override
    public List<Menu> findAll() {
        return menus;
    }

    @Override
    public Optional<Menu> findById(int id) {
        for (Menu m : menus) {
            if (m.getId() == id) {
                // 절대 null이 아닐 때
                return Optional.of(m);
            }
        }
        // 확실히 null 일 때
        return Optional.empty();
    }

    @Override
    public void add(Menu menu) {
        menus.add(menu);
    }
}
