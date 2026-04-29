import vo.LeeMinYoung;

import java.util.HashMap;
import java.util.Map;

public class MapTest {
    public static void main(String[] args) {
        Map<String, LeeMinYoung> minYoungMap = new HashMap<>();
        LeeMinYoung lee = new LeeMinYoung("이민영", 20, 30);
        LeeMinYoung park = new LeeMinYoung("박민영", 40, 10);
        minYoungMap.put("이민영", lee);
        minYoungMap.put("박민영", park);
        System.out.println("size : " + minYoungMap.size());
        for (String key : minYoungMap.keySet()) {
            System.out.println("key : " + key + " / value : " + minYoungMap.get(key).toString());
        }
    }
}
