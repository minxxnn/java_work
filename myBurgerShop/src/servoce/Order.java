package servoce;

import BurgerShop.Burger;
import Rider.Rider;

import java.util.concurrent.TimeUnit;


public class Order {
    private Burger[] menus;
    private Rider rider;

    public Order(Burger[] menus, Rider rider) {
        this.menus = menus;
        this.rider = rider;
    }

    public void order() {
        try {
            TimeUnit.SECONDS.sleep(3);
            System.out.println(rider.getRiderNumber() + " 번 라이더 : 픽업완료");

            TimeUnit.SECONDS.sleep(3);
            System.out.println(rider.getRiderNumber() + " 번 라이더 : 배달 중");

            TimeUnit.SECONDS.sleep(3);
            System.out.println(rider.getRiderNumber() + " 번 라이더 : 도착완료");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void open() {
        System.out.println("===== 주문 내역 ======");

        for (Burger burger : menus) {
            System.out.println(burger);
        }
    }
}
