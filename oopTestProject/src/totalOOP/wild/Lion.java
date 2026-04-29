package totalOOP.wild;

import totalOOP.impl.WildAnimal;

public class Lion extends WildAnimal {
    @Override
    public void attack() {
        System.out.println("발톱으로 공객");
    }
}
