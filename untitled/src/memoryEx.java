public class memoryEx {

    static  int sum = 20;


    int value = 50;


    static void a() {
        int n1 = 1;

        System.out.println("a()의 n1 :"+n1);
    }

    public  static void main(String []args){

        a();

        System.out.println("sum : "+sum);

        memoryEx m = new memoryEx();
        System.out.println("value : "+ m.value);
    }
}
