package CH06;

import java.util.Scanner;

public class MenuDoWhile {
    public static void  main(String []args){

        Scanner sc = new Scanner(System.in);
        int choice;

        do{
            System.out.println("1.커피  2.주스   3.물   (1~3 입력)");
            System.out.print("선택:");
            choice = sc.nextInt();
        } while (choice <1 || choice >3);
        System.out.println(choice + "번을 선택하셨습니다.");
    }

}
