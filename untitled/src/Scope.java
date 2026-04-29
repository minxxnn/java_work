public class Scope {
    public  static void main(String[] args) {

        int x = 10;

        if (x > 5) {
            int y =20;
            System.out.println("블록 안 x = " + x);
            System.out.println("블록 안 y = " + y);
        }

        System.out.println("블록 밖 x =" + x);
    }
}
