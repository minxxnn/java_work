package composition;

import java.util.concurrent.TimeUnit;

public class CompMain {
    public static void main(String[] args) throws InterruptedException {
        TimeUnit.SECONDS.sleep(3);
        // 엔진 구매
        Engine sEngine = new Engine();
        // 자동차 구매
        Car sonata = new Car("소나타", sEngine);
        sonata.drive();
        sonata.park();
        // 소나타 인스턴스의 엔진에 직접 접근
        sonata.getEngine().stop();

        // 티코 생성
        Car tico = new Car("티코", new Engine());

        // 전기자동차 사기
        Car tesla = new Car("테슬라", new Battery());
        tesla.electricDrive();
        tesla.electircPark();
    }
}
