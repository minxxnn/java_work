import vo.LeeMinYoung;

public class MainKim {
    public static void main(String[] args) {
        LeeMinYoung minYoung = new LeeMinYoung();
        minYoung.setName("김민영");
        System.out.println(minYoung.getName());
        LeeMinYoung young = new LeeMinYoung();
        young.setName("미녕이");
        LeeMinYoung baby = new LeeMinYoung("민영", 3.2, 0);
        System.out.printf("하이");
    }
}
