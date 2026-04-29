package equalsAndHashCodeTest;

import java.util.HashSet;
import java.util.Set;

public class EqualTest {
    public static void main(String[] args) {
        // 기본형(primitive type) : == 비교
        // 기본형은 스택에 생성 .. 값 자체 비교
        int a = 3;
        int b = 3;
        System.out.println(a == b);
        line();
        // String 리터럴(Literal) : 문자열 -- String Constant Pool 생성
        // 풀에 이미 같은 리터럴이 있으면 재활용 한다.
        String str1 = "장원영";
        String str2 = "장원영";
        System.out.println("== : " + (str1 == str2));
        System.out.println("equals() : " + str1.equals(str2));
        line();
        // 객체로 생성한 후에 비교
        String str3 = new String("안유진");
        String str4 = new String("안유진");
        System.out.println("str3 == str4 : " + (str3 == str4)); //주소비교
        System.out.println("str3.equals(str4) : " + str3.equals(str4)); // 값 비교
        // 결론 : 단일 String으로 선언된 애들은 equals()로 비교한다.
        line();
        System.out.println("객체 비교");
        Person p1 = new Person("홍길동", 10);
        Person p2 = new Person("홍길동", 10);
        System.out.println("p1 == p2 : " + (p1 == p2)); //주소비교
        System.out.println("p1.equals(p2) : " + p1.equals(p2)); // 값 비교
        System.out.println("클래스 내 이름으로 비교 : " + p1.getName().equals(p2.getName()));
        line();
        System.out.println(p1);
        System.out.println(p2);
        line();
        System.out.println("hashcode 출력");
        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());

        // 두 개의 인스턴스를 Set에다가 넣어서 갯수 확인
        Set<Person> set = new HashSet<>();
        set.add(p1);
        set.add(p2);
        System.out.println("set.size() : " + set.size());
    }

    static void line(){
        System.out.println("=====================");
    }

    // 두 개 인스턴스를 같은 것으로 인식하도록 만들려면
    // equals와 hashcode()를 모두 overriding 해 줘야 한다.

}
