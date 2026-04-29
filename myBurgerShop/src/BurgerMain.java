import hamburger.Burger;
import hamburger.CheeseBurger;
import hamburger.ChickenBurger;
import hamburger.ShrimpBurger;
import rider.Rider;
import service.Order;

public class BurgerMain {
    public static void main(String[] args) throws InterruptedException {
        Burger[] menuArr = new Burger[3];
        menuArr[0] = new CheeseBurger();
        menuArr[1] = new ShrimpBurger();
        menuArr[2] = new ChickenBurger();
        // 라이더 생성
        Rider rider = new Rider("1000");
        Order order = new Order(menuArr, rider);
        order.order();
        order.open();
    }
}
