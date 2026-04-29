package vo;

public class Idol extends Object{
    private String group;
    private String name;
    private int age;
    private String position;

    // 아이돌의 기능
    public void sing(String name) {
        // 이름을 입력받아서 누구누구가 노래해요
        System.out.println(name + "가 노래해요");
    }
    public String dance(String name){
        return name + "가 춤춰요";
    }


    // 내 클래스의 private  변수를 수정하는 방법
    // 읽으려면 Getter

    public String getGroup() {
        return group;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }

    // 변경하려면 Setter

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    // 모든 값을 받아서 생성하는 생성자
    public Idol(String group, String name, int age, String position) {
        this.group = group;
        this.name = name;
        this.age = age;
        this.position = position;
    }

    @Override
    public String toString() {
        return "Idol{" +
                "group='" + group + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", position='" + position + '\'' +
                '}';
    }
}
