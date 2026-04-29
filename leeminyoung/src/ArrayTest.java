import vo.LeeMinYoung;

import java.util.ArrayList;
import java.util.List;

public class ArrayTest {
    public static void main(String[] args) {
        int[] intArr = new int[3];
        intArr[0] = 1;
        System.out.println(intArr[0]);
        intArr[1] = 2;
        intArr[2] = 3;
        intArr[0] = 7;
        System.out.println(intArr[0]);

        LeeMinYoung lee_1 = new LeeMinYoung("이민영", 10, 1);
        LeeMinYoung lee_2 = new LeeMinYoung("김민영", 20, 3);
        List<LeeMinYoung> minYoungList = new ArrayList<>();
        minYoungList.add(lee_1);
        minYoungList.add(lee_2);
        System.out.println("size : " + minYoungList.size());
        System.out.println(minYoungList.get(0).getName());

    }
}
