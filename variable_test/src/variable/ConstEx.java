package variable;
// const : 상수
// 상수 : 그 값이 프로그램 실행 시 늘 동일값으로 변경 불가
// 빨강색 글은 모두 예약어(key - word)
public class ConstEx {
    final int MAX_MEMBER = 6;
    final static int MIN_MEMBER = 3;

    public static void main(String[] args) {
        ConstEx constEx = new ConstEx();
        System.out.println("아이브 멤버의 최대 인원은 : " + constEx.MAX_MEMBER);
        System.out.println("최소 인원은 : " + ConstEx.MIN_MEMBER);
    }
}
