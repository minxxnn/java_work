package collection;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SetTest {
    public static void main(String[] args) {
        // set은 순서가 없고 중복을 허용하지 않음.
        // 사용법은 ArrayList와 같다.
        Set<String> fruits = new HashSet<>(Arrays.asList("apple", "banana"));
        fruits.add("grape");
        fruits.add("mango");
        fruits.add("banana");
        System.out.println("size :  " + fruits.size());
        System.out.println(fruits);
    }
}
