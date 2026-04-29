package vo;

public class Member extends Idol{
    public Member(String group, String name, int age, String position) {
        // super() : 부모 생성자를 호출
        super(group, name, age, position);
    }

    @Override
    public void sing(String name) {
        System.out.println("내가 부모것을 바꾸었다.");
    }

    public void sleep() {
        System.out.println("졸려요");
    }
}
