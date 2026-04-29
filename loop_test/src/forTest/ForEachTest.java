package forTest;
// 배열의 내용만 순회
public class ForEachTest {
    public static void main(String[] args) {
        int[] intArr = {10, 20, 30};
        String[] strArr = {"사과", "배", "딸기"};
        // 정수배열 내용 출력
        for (int myNumber : intArr) {
            System.out.println(myNumber);
        }
        // 문자열 배열 내용 출력
        for (String fruit : strArr){
            System.out.println(fruit);
        }
    }
}
