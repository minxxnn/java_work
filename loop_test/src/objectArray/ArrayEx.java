package objectArray;

import java.util.Arrays;

// 정의된 배열을 여러형태로 가공하는 기능 제공하는 클래스
// Arrays 클래스안에 정의된 메서드를 활용
public class ArrayEx {
    public static void main(String[] args) {
        int[] scores = {85, 92, 78, 95, 88, 90};
        System.out.println("정렬 전 : " + Arrays.toString(scores));
        // 정렬 진행
        Arrays.sort(scores);  // 원본 자체가 변경 됨.
        System.out.println("정렬 후 : " + Arrays.toString(scores));
        // 특정 값 찾기 : 78의 색인을 찾기
        int findNumber = 90;
        int index = Arrays.binarySearch(scores, findNumber);
        System.out.println(findNumber + "점의 인덱스 값은 :  " + index);
        // 배열 복사
        int[] copy = Arrays.copyOf(scores, 3); // 앞에서 3개 복사
        System.out.println("복사본(3개) :  " + Arrays.toString(copy));
    }
}
