package basicOOP;

public class PeopleApp {
    public static void main(String[] args) {
        People jang = new People("장원영", 1);
        jang.cry();

        People hong = new People();
//        hong.name = "홍길동";
//        hong.age = 2;
//        hong.name = "홍길똥";
        hong.setName("홍길똥");
        hong.setAge(0);
//        System.out.println(hong.getName() + " : " + hong.getAge());
        hong.getInfo();
        hong.cry();

        People ahn = new People("안유진");
        ahn.getInfo();
    }
}
