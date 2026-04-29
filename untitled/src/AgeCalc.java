public class AgeCalc   {
    public static void main(String[] args) {

        int birthYear   = 2004;
        int currentYear = 2025;

        int koreanAge   =currentYear - birthYear + 1;
        int internationalAge    = currentYear - birthYear;

        double ageRatio = (double) internationalAge / currentYear * 100;

        System.out.println("이름      : 장원영");
        System.out.println("한국 나이  :"+ koreanAge + "세");
        System.out.println("만 나이    :"+internationalAge+"세");
        System.out.printf("나이 비율   : %.2f%%\n",ageRatio);
    }
}
