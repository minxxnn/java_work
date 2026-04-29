package ifAndForTest;

public class TestEx {
    public static void main(String[] args) {
        int sum = 0;

        for (int i = 0; i <= 10; i++) {
            if (i == 5) {
                return;
            }
            sum = sum + i;
        }
        System.out.println(sum);
    }
}
