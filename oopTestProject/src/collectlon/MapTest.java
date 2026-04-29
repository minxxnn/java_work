package collectlon;

import java.util.HashMap;
import java.util.Map;

//자료를 키와 갑의 쌍으로 저장하고 관리하는 자료구조
//mongoDB 저장 구저와 유사
public class MapTest {
    public static void main(String[] args) {
        Map<String, Integer> store = new HashMap<>();
        store.put("water",1 );
        store.put("frults",5);
        store.put("animal",7);
        //리스트에 같은 인덱스로 추가하면: 밀려서 저장
        //맵은 같은 키로 추가하면, Update
        //맵은 키가 새거면 추가, 존재하면 업데이트
        store.put("water",10);
        //키 : water, rkqt:10
        System.out.println("water :"+store.get("water"));
        //존재 여부 확인
        //키 존재 확인
        System.out.println(store.containsKey("Frults"));
        System.out.println(store.containsValue(7));
        //frults 삭제
        System.out.println(store.remove("frults"));
        //출력
        //1.키 뭉치로 순회하면서 출력
        for (String key : store.keySet()){
            System.out.println(key + ";"+store.get(key));
        }
        //2. 키와 값으로 출력(forEach)
        //stream = Lembda 표현식
        store.forEach((key,value)->
                        System.out.println(key+";"+value)
                );

    }
}
