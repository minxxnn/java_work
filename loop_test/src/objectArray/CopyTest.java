package objectArray;

import java.util.Arrays;

public class CopyTest {
    public static void main(String[] args) {
        int[] original = {1, 2, 3};
        // 얕은 복사 - 주소복사
        int[] copy = original;
        copy[0] = 10;
        System.out.println("original : " + Arrays.toString(original));
        System.out.println("copy : " + Arrays.toString(copy));
        // 깊은 복사 - 완전히 구조를 따로 만들어서 복사
        int[] copy2 = Arrays.copyOf(original, original.length);
        copy2[0] = 20;
        System.out.println("original : " + Arrays.toString(original));
        System.out.println("copy2 : " + Arrays.toString(copy2));
    }
}
