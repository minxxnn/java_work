package variable;

public class IveMember {
    public static void main(String[] args) {
        // 프리미티브(Primitive)타입 : int, long, double, boolean
        // 문자열 변수선언
        // "="는 같다의 의미 X, 대입
        // 같다는 의미는 "=="
        String name = "장원영";
        // 정수형 변수 선언
//        int age = 21;
//        long birthYear = 2001;
        System.out.println("이름 : " + name);
        Integer age = 20;
        int intAge = 20;
        Long birthYear = 2_000L;
        System.out.println("나이 : " + age);
        System.out.println("태어난 해 : " + birthYear);

        // 실수의 변수 선언 : double
        double height = 172.3;
        System.out.println("키 : " + height + "cm");
        char initial = 'I';
        System.out.println("그룹 이름 : " + initial + "VE");
        // 논리값 표현 데이터 타입 : boolean = true or false
        boolean isLeader = false;
        System.out.printf("리더 : " + isLeader);

        // 객체(Object) 타입
        String strName = "안유진";
        // 배열의 선언
        int[] scores = {95, 87, 92};
    }
}
