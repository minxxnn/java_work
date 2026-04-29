package collectlon;

import java.util.ArrayList;
import java.util.List;

public class ArrayListTest {
    public static void main(String[] args) {
        // <> : 제네릭
        List<String> colors = new ArrayList<>();

        //추가
        colors.add("black");
        colors.add("white");
        colors.add("pink");
        colors.add("black");
        System.out.println("colors size :"+colors.size());
        //인덱스로 접근(인덱스 : 0 ~ size()-1;
        System.out.println("1번 인덱스 값 :"+colors.get(1));
        //전체 출력
        for(String color : colors){
            System.out.println(color);
        }
        System.out.println("================");
        //삭제 처리
        colors.remove(3);
        for(String color : colors){
            System.out.println(color);
        }
        System.out.println("================");
        //삭제 처리
        colors.add(1, "blue");
        colors.remove(1);
        for(String color : colors){
            System.out.println(color);
        }
        //blue 색상을 1번째에 추가


        System.out.println("================");
        //0번째 자리의 black ----> yellow로 바꾸기
        colors.set(0,"yellow");
        for(String color : colors){
            System.out.println(color);
        }
        //black이 있는지 확인하기
        System.out.println(colors.contains("black"));
    }
}
