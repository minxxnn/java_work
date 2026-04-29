import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListAndMap {
    public static void main(String[] args) {
        Map<String, List<String>> myFavoriteFruitsList = new HashMap<>();
        List<String> fruits = new ArrayList<>();
        String name_1 = "이민영";
        fruits.add("사과");
        fruits.add("딸기");
        myFavoriteFruitsList.put(name_1, fruits);
        String name_2 = "박민영";
        List<String> fruits_2 = new ArrayList<>();
        fruits_2.add("수박");
        fruits_2.add("오렌지");
        myFavoriteFruitsList.put(name_2, fruits_2);
        // 박민영의 좋아하는 과일
        List<String> likeFruits = myFavoriteFruitsList.get("이민영");
        System.out.println(likeFruits);
        List<String> likeFruits_2 = myFavoriteFruitsList.get("박민영");
        System.out.println(likeFruits_2);
    }
}
