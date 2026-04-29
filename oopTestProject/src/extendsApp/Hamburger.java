package extendsApp;

public class Hamburger {
    private String name;
    private String bread;
    private String veggie;
    private int price;

    public Hamburger(){}
    public Hamburger(String name, String bread, String veggie, int price) {
        this.name = name;
        this.bread = bread;
        this.veggie = veggie;
        this.price = price;
    }


    public void info() {
//        System.out.println("이름 : " + name);
//        System.out.println("재료 : " + bread + ", " + veggie);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBread() {
        return bread;
    }

    public void setBread(String bread) {
        this.bread = bread;
    }

    public String getVeggie() {
        return veggie;
    }

    public void setVeggie(String veggie) {
        this.veggie = veggie;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
