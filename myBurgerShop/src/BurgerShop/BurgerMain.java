package BurgerShop;

import Rider.Rider;
import servoce.Order;

public class BurgerMain {
    public static void main(String[] args) {
        Burger[] menuArr = new Burger[3];
        menuArr[0] = new CheeseBurger();
        menuArr[1] = new ChickenBurger();
        menuArr[2] = new ShrimpBurger();

        Rider rider =   new Rider("1000");

        Order order = new Order(menuArr, rider);

        order.order();
        order.open();
    }
}
