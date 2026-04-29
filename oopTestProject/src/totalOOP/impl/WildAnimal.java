package totalOOP.impl;

import totalOOP.struct.MoveWild;

public abstract class WildAnimal implements MoveWild {
    @Override
    public void up() {
        System.out.println("위로 이동");
    }

    @Override
    public void down() {
        System.out.println("아래로 이동");
    }

    @Override
    public void left() {
        System.out.println("왼쪽으로 이동");
    }

    @Override
    public void right() {
        System.out.println("오른쪽으로 이동");
    }

    @Override
    public void smell() {
        System.out.println("코로 냄새 맡기");
    }
    // 팀장이 구현해 준 메서드
    public void type() {
        System.out.println("나는 야생 동물입니다.");
    }

    public abstract void attack();
}
