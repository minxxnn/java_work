package basicOOP;

public class Car {
    private String brand;   // 현대, 기아...
    private String name;  // 소나타, 그랜저
    private String color;  // 블랙, 화이트
    private int engineType;  // 1000, 2000
    private int speed;

    public Car(String brand, String name, String color, int engineType) {
        this.brand = brand;
        this.name = name;
        this.color = color;
        this.engineType = engineType;
    }

    // speedUp
    public void speedUp(){
        if(speed >= 60){
            System.out.println("제한 속도는 60km 입니다.");
        } else {
            speed = speed + 20;
            System.out.println("현재 속도는 " + speed + "입니다.");
        }
    }

    // speedDown
    public void speedDown(){
        if(speed > 20){
            speed = speed - 20;
            System.out.println("현재 속도는 " + speed + "입니다.");
        } else {
            System.out.println("차가 멈췄습니다.");
        }
    }

    public Car() {}

    public String getBrand() {
        return brand;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getEngineType() {
        return engineType;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
