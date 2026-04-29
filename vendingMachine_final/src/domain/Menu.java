package domain;

public class Menu {
    private int id;
    private String name;
    private int price;
    private int stock;

    public Menu(int id, String name, int price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getStock() { return stock; }

    public void changeInfo(String name, int price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public void changePrice(int price) {
        this.price = price;
    }

    public void addStock(int amount) {
        this.stock += amount;
    }

    public boolean hasStock() {
        return stock > 0;
    }

    public void decreaseStock() {
        stock--;
    }

    @Override
    public String toString() {
        return id + ":" + name + "(" + price + "W)-" + stock + "개";
    }
}
