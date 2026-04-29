package basicOOP;

public class CarApp {
    public static void main(String[] args) {
        Car sonata = new Car("현대", "소나타", "흰색", 2000);
        // Car 안에
        // speedUp(), speedDown()
        // 한번 실행 할 때마다 20km 씩 증감하도록 합니다. "현재 속도는 00km입니다."
        // 최고 속도는 60km 이구요.... 넘어가면 "제한 속도는 60km 입니다."
        // 속도를 줄여서 0 km가 되면 "차가 멈췄습니다."

        for (int i = 1; i <= 5; i++) {
            sonata.speedUp();
        }
        for (int i = 1; i <= 5; i++) {
            sonata.speedDown();
        }
    }
}
