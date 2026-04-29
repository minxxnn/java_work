package variable;

public class MemoryEx {
    static int sum = 20;  // 전역변수, main() 실행 전에 이미 메모리에 올라감
    int value = 50;
    void a(){
        int n1 = 1;
        System.out.println("a() 함수의 n1 변수의 값 = " + n1);
    }
    static void b(){
        int n2 = 2;
        System.out.println("b() 함수의 n2 변수의 값 = " + n2);
    }

    public static void main(String[] args) {
        System.out.println(MemoryEx.sum);
        b();
        MemoryEx memoryEx = new MemoryEx();
        System.out.println("value : " + memoryEx.value);
        memoryEx.a();
    }
}
