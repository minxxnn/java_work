package polymorphism;

public class PolyMain {
    public static void main(String[] args) {
        // 자식 타입으로 생성
        PaekJongWon jong = new PaekJongWon();
        System.out.println(jong.name);
        jong.work();
        jong.meeting();
        System.out.println("-------------");
        // 그냥 부모만 상속
        Cooker cooker = new Cooker();
        System.out.println(cooker.name);
        cooker.work();

        // 부모 타입으로 자식 생성하기
        // 다형성(부모 바라보고 있다.)
        // 백종원 -> 손종원
        //Cooker p = new PaekJongWon();
        Cooker p = new SonJongWon();
        System.out.println(p.name);
        p.work();
        p.bank();
        // 완전 빙의된 개체 만들기
        //PaekJongWon pp = (PaekJongWon) p;
        //pp.meeting();
        // 임시 빙의하기
        //((PaekJongWon)p).meeting();
    }
}
