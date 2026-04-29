package vo;

import java.util.ArrayList;
import java.util.List;

public class ArrayListTest {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);
        list.add(7);
        System.out.println("size : " + list.size());
        for (Integer i : list) {
            System.out.println(i);
        }
        list.remove(0);
        System.out.println("size : " + list.size());

    }
}
