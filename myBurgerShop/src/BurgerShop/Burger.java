package BurgerShop;

public class Burger {
   private String name;
   private String bread;
   private String veggie;

   public Burger(String name, String bread, String veggie){
       this.name = name;
       this.bread = bread;
       this.veggie = veggie;

   }

    @Override
    public String toString() {
        return "버거이름:"+name+", 빵:"+bread+", 야채:"+veggie;
    }
}
