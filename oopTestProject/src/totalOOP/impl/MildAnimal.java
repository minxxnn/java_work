package totalOOP.impl;

import totalOOP.struct.MoveAble;

// MoveAble 인터페이스를 구현하는 Abstract 클래스
// MildAnimal 클래스는 모든 순한 동물의 부모클래스가 됨.
public abstract class MildAnimal implements MoveAble {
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

    // 인터페이스에서 받았지만 팀원이 구현해야 할 것.
    @Override
    public abstract void hide();

    // 팀장이 별도로 강제지시하는 메서드
    // 순한 동물별로 먹이활동을 하는 기능 팀원이 구현
    public abstract void gathering();

    // 팀장이 구현해 준 메서드
    public void type() {
        System.out.println("나는 순한 동물입니다.");
    }
}
