package basicOOP;

public class People {
    // 멤버변수
    private String name;
    private int age;

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("나이는 0 ~ 150 사이 값이어야 해요");
        }
    }

    // Getter
    public String getName(){
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    // 메서드(기능)
    // 이름과 나이를 출력해 주는 메서드를 생성
    public void getInfo() {
        System.out.println("이름 : " + this.name + ", 나이 : " + this.age);
    }

    void cry() {
        System.out.println(this.name + " 응애~ 응애~~");
    }
    // 이름과 나이를 받아서 사람을 생성
    public People(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public People(String name){
        // this() 는 자기자신의 생성자를 가리킨다.
        this(name, 0);
    }

    // 생성자(Default Constructor) : 기본생성자
    People() {
        System.out.println("사람이 태어났어요");
    }
}
