package equalsAndHashCodeTest;

import java.util.Objects;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Person person)) return false;
        return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    //    @Override
//    public boolean equals(Object obj) {
//        // 두 개가 같은 주소인 지 확인
//        if (this == obj) return true;
//        // obj로 받은 아이가 Person 타입인 지 비교
//        // 인스턴스가 동일한 놈인지 확인 메서드
//        if (! (obj instanceof Person p)) return false;
//        return age == p.age && name.equals(p.name);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(name, age);
//    }
}
