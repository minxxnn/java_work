package extendsApp;

public class HamburgerApp {
    public static void main(String[] args) {
        // 치즈버거
        CheeseHamburger cheeseHamburger = new CheeseHamburger(
                "치즈버거", "번", "양상추", 5000, "치즈"
        );
//        cheeseHamburger.info();
        // 치킨버거
        ChickenBurger chickenBurger = new ChickenBurger(
                "치킨버거", "번", "양상추", 6000, "치킨"
        );
//        chickenBurger.info();
        // 비프버거
        BeefBurger beefBurger = new BeefBurger(
                "비프버거", "번", "양상추", 10000, "비프"
        );
//        beefBurger.info();

        // 생성된 버거들을 menu에 담는다.
        Hamburger[] menu = new Hamburger[3];
        menu[0] = cheeseHamburger;
        menu[1] = chickenBurger;
        menu[2] = beefBurger;

        for (Hamburger h : menu) {
            h.info();
        }






//        CheeseHamburger cb = new CheeseHamburger();
//        System.out.println(cb.name);
//        System.out.println(cb.bread);
//        System.out.println(cb.veggie);
//        System.out.println(cb.cheese);
//        cb.info();
//        System.out.println("============");
//        CheeseHamburger cheeseHamburger =
//                new CheeseHamburger("치즈버거", 5000, "체다");
//        System.out.println(cheeseHamburger.name);
//        System.out.println(cheeseHamburger.bread);
//        System.out.println(cheeseHamburger.veggie);
//        System.out.println(cheeseHamburger.cheese);
//        cheeseHamburger.info();
    }
}
