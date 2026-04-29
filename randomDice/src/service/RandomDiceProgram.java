package service;

public class RandomDiceProgram {
    public static void main(String[] args) {
        // 1. 주사위 랜덤하게 만들기
        //int num = (int)(Math.random()*3)+1;
        // 2. 1~6까지 값 만들어서 확인하기
        //System.out.println(num);
        // 3. 배열 dice 에 저장하기
        // 배열선언하기
        int[] dice = new int[3];
        //int[] dice = {6, 1, 3};
        // 상금 담을 변수 생성
        int prize = 0;

        // 반복해서 3번 돌리고 주사위값을 각 배열에 넣는다.
        for (int i=0; i<dice.length; i++) {
            // 주사위 생성해서 각 배열에 넣기
            dice[i] = (int)(Math.random()*6)+1;
            System.out.println(dice[i]);
        }
        // 4. 조건
        // 4-1. 세 개 모두 같은 경우
        if(dice[0] == dice[1] && dice[0]==dice[2]){
            // 상금 만들기
            prize = 10000 + dice[0] * 1000;
            System.out.println("상금은 : " + prize);
        } else if(dice[0] == dice[1]){
            // 4-2. 두 개 같은 경우 , 같은 눈
            prize = 1000 + dice[0] * 100;
            System.out.println("상금은 : " + prize);
        } else if(dice[1] == dice[2]){
            prize = 1000 + dice[1] * 100;
            System.out.println("상금은 : " + prize);
        } else if(dice[0] == dice[2]) {
            prize = 1000 + dice[0] * 100;
            System.out.println("상금은 : " + prize);
        } else {
            // 4-3. 모두 다른 경우
            int maxDice = 0;
            for (int i=0; i < dice.length; i++){
                if(maxDice < dice[i]){
                    maxDice = dice[i];
                }
            }
            System.out.println("상금은 : " + maxDice * 100);
        }
    }
}
