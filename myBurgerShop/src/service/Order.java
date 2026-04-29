package service;

import hamburger.Burger;
import rider.Rider;

import java.util.concurrent.TimeUnit;

// 주문클래스는 생성될 때
// 주문한 버거 배열과 라이더를 주입받아야 합니다.
public class Order {
    private final Burger[] menus;
    private final Rider rider;
    public Order(Burger[] menus, Rider rider){
        this.menus = menus;
        this.rider = rider;
    }
    public void order() throws InterruptedException {
        TimeUnit.SECONDS.sleep(3);
        System.out.println(rider.getRiderNumber() + "번 라이더 : 픽업 완료");
        TimeUnit.SECONDS.sleep(3);
        System.out.println(rider.getRiderNumber() + "번 라이더 : 배달 중");
        TimeUnit.SECONDS.sleep(3);
        System.out.println(rider.getRiderNumber() + "번 라이더 : 도착 완료");
    }
    public void open(){
        System.out.println("==== 주문 내역 확인 ====");
        for (Burger burger : menus){
            System.out.println(burger);
        }
    }
}
