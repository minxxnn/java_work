package CH06;

public class VendingWhile  {
    public static void main(String []args) {

        int money = 3000;
        int price = 1000;
        int count = 0;

        while (money >= price){
            money -= price;
            count++;
            System.out.println(count + "번째 구매 완료. 잔액:"+money+"원");
        }
        System.out.println("총"+count+"개 구매. 잔돈:"+money+"원");
    }
}
