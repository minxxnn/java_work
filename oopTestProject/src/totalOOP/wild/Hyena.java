package totalOOP.wild;

import totalOOP.impl.MildAnimal;

public class Hyena extends MildAnimal {
    @Override
    public void hide() {
        System.out.println("냄새 맡기");
    }

    @Override
    public void gathering() {
        System.out.println("모으기");
    }
}
