package CH06;

public class ScoreAvg {
    public static void main(String[]args){

        String[] members = {"안유진","가을","레이","장원영","리즈","이서"};
        int[] scores = {95,0,88,92,0,87}; //0점 =  결설

        int sum = 0;
        int count = 0;

        for (int i = 0; i< scores.length; i++){
            if (scores[i]==0){
                System.out.println(members[i]+": 결설 (제외)");
                continue;  //0점은 합산에서 건너뜀
            }
            sum += scores[i];
            count++;
            System.out.println(members[i]+" : "+scores[i]+"점");
        }
        System.out.printf("평균 점수: %.1f점 (결석 %d명 제외)%n",
                (double)sum / count, scores.length - count);
    }
}
