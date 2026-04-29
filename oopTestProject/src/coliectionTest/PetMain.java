package coliectionTest;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PetMain {
    public static void main(String[] args) {
        Pet dog1 = new Pet("푸들",5   );
        Pet dog2 = new Pet("치와와", 10);
        Pet dog3 = new Pet("말티즈", 3);

        //List에 넣고 처리
        List<Pet> petList = new ArrayList<>();
        petList.add(dog1);
        petList.add(dog2);
        petList.add(dog3);

        System.out.println(petList.get(1));
        System.out.println("==================");
        //이름이 말티즈인 자료를 출력
        for (Pet pet : petList){
            if (pet.getName().equals("말티즈")){
                //나이를 3살로 바꾸기
                Pet.setAge(3);
                System.out.println(pet);
            }
        }
        Scanner sc = new Scanner(System.in);
        //새로운 강아지를 스캐너로 입력받아서 추가하기
        System.out.println("강아지 이름 입력:");
        String name = sc.next();
        System.out.println("강아지 나이 입력:");
        int age = sc.nextInt();
        //입력받은 강아지 이름과 나이로 새 강아지를 생성한다.
        Pet newDog = new Pet(name,age);
        //리스트에 추가한다.
        petList.add(newDog);
        System.out.println(petList);
        //수정할 이름을 입력받아서 나이 수정하기
        System.out.println("수정할 강아지 입력:");
        String updateName = sc.next();
        System.out.println("수정할 나이:");
        int updateAge = sc.nextInt();
        boolean x = true;
        for (Pet pet : petList){
            if(pet.getName().equals(updateName)){
                x = false;
                pet.setAge(updateAge );
                System.out.println(petList);
            }
        }
        if (x) System.out.println("없음");

        //삭제할 이름 입력받아서 삭제하기
    }
}
