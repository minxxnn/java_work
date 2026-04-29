package generic;

import equalsAndHashCodeTest.Person;

import java.util.ArrayList;
import java.util.List;

public class GenericMain {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Box<String> stringBox = new Box<>();
        stringBox.set("장원영");
        System.out.println(stringBox.get());

        Box<Integer> intBox = new Box<>();
        intBox.set(10);
        System.out.println(intBox.get());

        Person hong = new Person("홍길동", 25);
        Box<Person> personBox = new Box<>();
        personBox.set(hong);
        System.out.println(personBox.get());
    }
}
