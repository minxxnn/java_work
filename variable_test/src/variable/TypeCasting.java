package variable;

public class TypeCasting {
    // 캐스팅
    // 다운캐스팅(down-casting) : 큰그릇 -> 작은그릇(명시적형변환)
    // 업캐스팅(up-casting) : 작은그릇 -> 큰그릇(묵시적형변환)
    public static void main(String[] args) {
        int intA = 100;
        long longB = intA;
        long lngC = 1000L;
        int intB = (int) lngC;
//        int intC = 99999999999999999999999;  Overflow(오버플로우)
        double d = 173.5;
        float f = 173.5f;
        d = lngC;
        int newInt = (int) f;
    }
}
