package totalOOP.mild;

import totalOOP.impl.MildAnimal;

public class Monkey extends MildAnimal {
    @Override
    public void hide() {
        System.out.println("나무 위로 숨기");
    }

    @Override
    public void gathering() {
        System.out.println("바나나 따 먹기");
    }
}
