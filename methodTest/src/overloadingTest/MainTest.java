package overloadingTest;

public class MainTest {
    // OverloadingEx 클래스 안에 static 으로 생성
    // "==================="
    // 구분선을 출력하는 메서드 printLine()을 생성하고
    // 아래 메서드 실행 후에 한 줄씩 구분선을 그으세요.
    public static void main(String[] args) {
        // 클래스가 new를 통해서 메모리로 올라오면
        // 인스턴스(Instance)라고 부른다.
        // OverloadingEx()   -> 생성자
        OverloadingEx overloadingEx = new OverloadingEx();
        // 클래스가 읽혀지면서 OverloadingEx 안에 스태틱변수(메서드)가
        // 스태틱영역으로 올라온다.
        // 접근은 클래스이름으로 접근한다.
        String myName = OverloadingEx.myName;

        // . : 클래스 접근자
        overloadingEx.printMessage();
        OverloadingEx.printLine();
        String hong = overloadingEx.printMessage("홍길동");
        System.out.println(hong);
        OverloadingEx.printLine();
        overloadingEx.printMessage("장원영",20);
        OverloadingEx.printLine();
        overloadingEx.printMessage("안유진", 21, 171.3);
        OverloadingEx.printLine();
    }
}
