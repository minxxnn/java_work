package composition;

public class Engine {
    private int power = 2000;
    public void start(){
        System.out.println("엔진 시동~  부릉...");
    }
    public void stop(){
        System.out.println("엔진 정지... 조용~");
    }
}
