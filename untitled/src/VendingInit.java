import javax.swing.*;

public class VendingInit {

    static String[] menu;
    static int[]    price;

    static {
        System.out.println("자판기 초기화 중...");
        menu    =   new String[]{"커피","주스","물"};
        price   =   new int[]{1500,1000,500};
        System.out.println("초기화 완료!");
    }

    public static void main(String[]args){
        for (int i = 0; i < menu.length; i++){
            System.out.println(menu[i]+":"+price[i]+"원")    ;
        }
    }
}
