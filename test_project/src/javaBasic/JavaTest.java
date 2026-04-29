package javaBasic;

class MyClass{
    static String name = "홍길동";
    String myName = "장원영";
    int age = 10;
    Integer age2 = 10;

    void print() {
        System.out.println();
    }
}

public class JavaTest {
    static int b = 4;
    public static void main(String[] args) {
        int a = 3;
        Integer b = 4;
        int k = 3;
        double o = 4;
        k = (int) o;
        String c  = "abc";
        boolean result = c.contains("b");


        System.out.println("b 있냐? " + result);

        System.out.println(MyClass.name);

        MyClass myClass = new MyClass();
        System.out.println(myClass.age);
        myClass.myName = "이민영";
        System.out.println(myClass.myName);

        MyClass min = new MyClass();
        min.myName = "김형민";
        System.out.println(min.myName);
    }
}
