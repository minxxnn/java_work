public class VendingCounter {

    static  int totalSold = 0;
    int stock = 10;

    void sell() {
        if (stock > 0) {
            stock--;
            totalSold++;
        }
    }

    public static void main(String[] args) {

        VendingCounter v1 = new VendingCounter();
        VendingCounter v2 = new VendingCounter();

        v1.sell();
        v1.sell();
        v2.sell();

        System.out.println("1층 재고  : " + v1.stock);
        System.out.println("2층 재고  : " + v2.stock);
        System.out.println("총 판매량 : " + totalSold);

    }
}
