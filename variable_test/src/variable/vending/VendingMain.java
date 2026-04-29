package variable.vending;

public class VendingMain {
    public static void main(String[] args) {
        System.out.println(args[0]);
        // 자판기를 1층과 2층에 설치한다.
        // 1층용 자판기를 생성한다.
        VendingCounter v1 = new VendingCounter();
        // 1층 자판기에서 1개 뽑아본다. - 테스트
        // 1층 자판기 재고 확인
        System.out.println("1층 자판기 현재 수량 : " + v1.stock);
        // 1층 자판기에서 1개 뽑아본다.
        v1.sell();
        // 1층 자판기 재고와 전체 판매량 확인하기
        System.out.println("1층 자판기 현재 수량 : " + v1.stock);
        System.out.println("총 판매 수량 확인 : " + VendingCounter.totalSold);

        VendingCounter v2 = new VendingCounter();
        // 2층 자판기에서 1개 뽑아본다. - 테스트
        v2.sell();
        // 2층 자판기 재고 확인
        // 전체 판매수량 확인
        System.out.println("2층 자판기 현재 수량 : " + v2.stock);
        System.out.println("총 판매 수량 확인 : " + VendingCounter.totalSold);
    }
}
