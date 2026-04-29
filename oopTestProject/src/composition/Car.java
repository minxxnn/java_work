package composition;

public class Car {
    private String name;
    private Engine engine;
    private Battery battery;

    // Engine의 Getter 생성
    public Engine getEngine(){
        return this.engine;
    }

    // 생성자
    public Car(String name, Engine engine){
        this.name = name;
        this.engine = engine;
    }
    public Car(String name, Battery battery){
        this.name = name;
        this.battery = battery;
    }
    // 내연기관 기능 구현
    public void drive(){
        engine.start();
        System.out.println("주행 중....");
    }
    public void park(){
        System.out.println("주차 완료");
        engine.stop();
    }
    // 전기차 용
    public void electricDrive(){
        battery.start();
        System.out.println("주행 중....");
    }
    public void electircPark(){
        System.out.println("주차 완료");
        battery.stop();
    }
}
