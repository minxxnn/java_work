package extendsApp;

public class BeefBurger extends Hamburger{
    private String beef;

    public BeefBurger(){}
    public BeefBurger(String name, String bread, String veggie, int price, String beef) {
        super(name, bread, veggie, price); // 부모의 생성자 호출
        this.beef = beef;  // 자식 꺼
    }

    // 부모가 갖고 있는 메서드를 재정의(Overriding : 오버라이딩)

    @Override
    public void info() {
        System.out.println(getName() + "에 " + beef + "있음.");
    }

    @Override
    public String toString() {
        return "CheeseHamburger{" +
                "beef='" + beef + '\'' +
                ", name='" + getName() + '\'' +
                ", bread='" + getBread() + '\'' +
                ", veggie='" + getVeggie() + '\'' +
                ", price=" + getPrice() +
                '}';
    }
}
