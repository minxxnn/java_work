package vo;

public class LeeMinYoung extends Object{
    private String name;
    private double weight;
    private int age;

    // 생성자
    public LeeMinYoung(){}
    public LeeMinYoung(String name, double weight, int age){
        this.name = name;
        this.weight = weight;
        this.age = age;
    }

    public double getWeight() {
        return this.weight;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "name : " + name + ", weight : " + weight + ", age : " + age;
    }
}
