package variable.vending;
// 자판기 클래스
// 각 층마다 자판기를 한 대씩 설치
// 각 자판기마다 초기 재고 수는 10개
// 각 자판기만다 판매된 총 수량을 알고 싶어요...
public class VendingCounter {
    // 총 판매 수량 확인용 변수(static)
    static int totalSold = 0;
    // 각 자판기 기본 수량(재고)
    int stock = 10;
    // 물건이 하나 팔리면 취할 동작을 구현 -> 메서드
    void sell() {
        // 1. 자기 재고에서 하나 뺀다.
        // 재고가 0 이상일 때만 1개씩 뺀다.
        if (stock > 0) {
            stock = stock - 1;
            System.out.println("콜라 1개가 나왔어요");
            // 2. 전체 판매수량을 하나 증가시킨다.
            totalSold = totalSold + 1;
        }
    }
}
