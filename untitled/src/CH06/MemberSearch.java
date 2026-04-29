package CH06;

public class MemberSearch {
    public static void main(String []args){

        String[] members = {"인유진","가을","레이","장원영","리즈","이서"};
        String  target = "장원영";
        int foundIdx = -1;

        for (int i = 0; i < members.length; i++){
            if (members[i].equals(target)){
                foundIdx = i;
                break;  //찾았으면 더 볼 필요 없음
            }
        }
        if (foundIdx != -1){
            System.out.println(target + "은(는)"+(foundIdx+1)+"번째 멤버입니다.");
        } else {
            System.out.println("멤버를 찾을 수 없습니다.");
        }
    }
}
