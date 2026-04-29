package CH06;

public class ForEachEx {
    public static void main(String []args){
        String [] members = {"안유진","가을","레이","장원영","리즈","이서"};

        //for 버전 - 인덱스 필요할 때
        for (int i = 0; i<members.length; i++){
            System.out.println((i+1)+". "+members[i]);
        }
        System.out.println();

        //for-each 버전 - 요소만 꺼낼 때
        for (String member : members){
            System.out.println("."+member);
        }
    }
}
