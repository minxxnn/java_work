package polymorphism;

public class PaekJongWon extends Cooker{
    String name = "사업가";
    // 부모의 work()를 재정의
    @Override
    public void work(){
        System.out.println("사업을 합니다.");
    }
    public void meeting(){
        System.out.println("전략회의를 합니다.");
    }
}
