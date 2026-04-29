package vo;

public class Newjeans {
    // 쿠팡 이츠에서 배달해서 주문...
    // final : 상수 --- 변하지 않는
    private final Cupang cupang;

    public Newjeans(Cupang cupang) {
        this.cupang = cupang;
    }

//    public Newjeans(Cupang cupang) {
//        this.cupang = cupang;
//    }

    public void selectMenu(String menu) {
        cupang.order(menu);
    }
}
