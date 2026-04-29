package totalOOP.mild;

import totalOOP.impl.MildAnimal;

public class Cow extends MildAnimal {
    @Override
    public void hide() {
        System.out.println("외양간으로 숨기");
    }

    @Override
    public void gathering() {
        System.out.println("풀 뜯어 먹기");
    }
}
