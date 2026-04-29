package totalOOP;

import totalOOP.impl.MildAnimal;
import totalOOP.impl.WildAnimal;
import totalOOP.mild.Monkey;
import totalOOP.struct.MoveAble;
import totalOOP.wild.Hiena;
import totalOOP.wild.Lion;

public class AnimalMain {
    static void joyStick(MildAnimal animal) {
        animal.down();
        animal.hide();
        animal.gathering();
        animal.type();
    }

    static void joyStick(WildAnimal animal) {
        animal.down();
        animal.smell();
        animal.attack();
        animal.type();
    }

    public static void main(String[] args) {
        System.out.println("== 순한동물 ==");
        joyStick(new Monkey());

//        MildAnimal monkey = new Monkey();
//        monkey.down();
//        monkey.hide();
//        monkey.gathering();
//        monkey.type();
        System.out.println("== 야생 동물 ==");
        joyStick(new Lion());
        joyStick(new Hiena());
//        WildAnimal lion = new Lion();
//        lion.down();
//        lion.smell();
//        lion.attack();
//        lion.type();
    }
}
