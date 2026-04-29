public class IveIntro {
    public static void main(String[] args) {
        // 주석 : 프로그램 수행과 무관
        // 한줄 주석은 "//" 표기
        // 주석은 프로그램 흐름의 설명을 기록
        System.out.println("=========");
        System.out.println("IVE 소개");
        System.out.println("소속사 : 스타쉽 엔터테인먼트");
        // 자바 JDK 17버전부터 추가된 기능
        // 텍스트 블럭(Text block)
        String data = """
                데뷔일 : 2021년 12월 1일
                멤버 수 : 6명
                =============
                멤버 : 안유진, 가을, 레이, 장원영, 이서, 리즈
                =============
                """;
        System.out.println(data);
    }
}
