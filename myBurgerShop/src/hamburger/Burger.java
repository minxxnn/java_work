package hamburger;

public class Burger {
    private String name;  // 햄버거 이름 저장용
    private String bread;  // 번 종류
    private String veggie; // 양상추

    // 3개 멤버를 갖는 생성자 만들기
    public Burger(String name, String bread, String veggie){
        this.name = name;
        this.bread = bread;
        this.veggie = veggie;
    }
    @Override
    public String toString(){
        return "버거이름 : " + name + ", 번 : " + bread + ", 야채 : " + veggie;
    }
}
