package collectionTest;

import java.util.*;

public class PetSetAndMap {
    public static void main(String[] args) {
        Set<Pet> setList = new HashSet<>();
        Pet p1 = new Pet("푸들", 2);
        Pet p2 = new Pet("포메", 5);
        setList.add(p1);
        setList.add(p2);
        setList.add(p1);
        System.out.println(setList);
        // 맵 테스트
        Map<String, Pet> store = new HashMap<>();
        store.put(p1.getName(), p1);
        store.put(p2.getName(), p2);
        // 수정하기
        Scanner sc = new Scanner(System.in);
        System.out.println("수정할 이름 입력 : ");
        String name = sc.next();
        if(! store.containsKey(name)) System.out.println("없음");
        System.out.println("나이 입력 : ");
        int age = sc.nextInt();
        // 기존 자료 찾아서 나이 수정 후 다시 넣기
        Pet updatePet = store.get(name);
        updatePet.setAge(age);
        store.put(name, updatePet);
        for (String key : store.keySet()){
            System.out.println(store.get(key));
        }
    }
}
