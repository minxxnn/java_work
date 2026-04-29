package forTest;

public class BasicFor {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        for (int i = 0; i < arr.length; i++) {
            // 문제는 주어진 배열의 맨 마직막을 제외한 나머지 출력
            if(i == (arr.length-1)){
                return;
            } else {
                System.out.println(arr[i]);
            }
        }
    }
}
