package extendsApp;

// 상속 : extends
public class CheeseHamburger extends Hamburger {
    // Hamburger ham = new Hamburger();
//    String name = "치즈햄버거";
    private String cheese;

    public CheeseHamburger(){}
    public CheeseHamburger(String name, String bread, String veggie, int price, String cheese) {
        super(name, bread, veggie, price); // 부모의 생성자 호출
        this.cheese = cheese;  // 자식 꺼
    }

    // 부모가 갖고 있는 메서드를 재정의(Overriding : 오버라이딩)

    @Override
    public void info() {
        System.out.println(getName() + "에 " + cheese + "있음.");
    }

    @Override
    public String toString() {
        return "CheeseHamburger{" +
                "cheese='" + cheese + '\'' +
                ", name='" + getName() + '\'' +
                ", bread='" + getBread() + '\'' +
                ", veggie='" + getVeggie() + '\'' +
                ", price=" + getPrice() +
                '}';
    }
}
