package composition;

public class Battery {
    private int power = 2000;
    public void start(){
        System.out.println("전기차 시동~  조용...");
    }
    public void stop(){
        System.out.println("전기차 정지... 전원 꺼짐~");
    }
}
