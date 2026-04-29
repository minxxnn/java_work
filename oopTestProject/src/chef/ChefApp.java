package chef;

public class ChefApp {
    public static void main(String[] args) {
        // 기본 셰프를 생성한 후 테스트
        Chef baekChef = new Chef("백종원", "된장찌개");
        baekChef.introduce();
        baekChef.work();
        System.out.println(baekChef);  // toString 출력
        System.out.println("===== 사업가 모드 ======");
        BusinessChef businessChef =
                new BusinessChef("백종원", "된장찌개", "더본코리아", 2500);
        businessChef.introduce();
        businessChef.work();
        businessChef.openBranch("성빈센트병원");
        System.out.println(businessChef);
    }
}
