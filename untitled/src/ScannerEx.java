import java.util.Scanner; //Scanner 사용을 위한 import 필수



public class ScannerEx {
    public static void main(String []args   ){

        Scanner sc  =   new Scanner(System.in);  //키보드 입력을 받는 Scanner생성

        System.out.print("이름을 입력하세요: ");
        String name =   sc.next();  //문자열 입력(공백 전까지)

        System.out.print("나이를 입력하세요: ") ;
        int age = sc.nextInt();   //정수 입력

        System.out.print("키를 입력하세요: ");
        double height = sc.nextDouble(); //실수 입력

        System.out.println("이름:"+name+", 나이:" +age+", 키"+height);
    }

}
