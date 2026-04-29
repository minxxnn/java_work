package CH01;

public class MyIntroTextBlock {
    public static void main(String[] args) {
        System.out.println("=============");
        System.out.println("👋 자기소개");
        System.out.println("=============");
        System.out.println("이름 : 이민영");
        System.out.println("나이 : 23");
        System.out.println("=============");
        String intro = """
                =============
                👋 자기소개
                =============
                이름 : 이민영
                나이 : 23
                =============
                """;
        System.out.println(intro);
    }
}
