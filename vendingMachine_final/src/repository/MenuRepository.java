package repository;

import domain.Menu;

import java.util.List;
import java.util.Optional;

public interface MenuRepository {
    List<Menu> findAll();
    Optional<Menu> findById(int id);
    void add(Menu menu);
}
