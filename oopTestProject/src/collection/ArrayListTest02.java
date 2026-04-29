package collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ArrayListTest02 {
    public static void main(String[] args) {
        // 리스트 초기화
        List<String> colors = new ArrayList<>(Arrays.asList("black", "white"));

        // 전체 출력
        System.out.println(colors.toString());

        // 1. for~Each  를 이용해서 출력
        for (String color : colors) {
            System.out.println(color);
        }

        // 2. iterator를 이용한 출력 - 컨베이어벨트 만들어서 자료 넣어주기
        // 회전을 시키면서 바로 삭제할 경우
        Iterator<String> iterator = colors.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
            if (iterator.next().equals("white")) {
                iterator.remove();
            }
        }
    }
}
