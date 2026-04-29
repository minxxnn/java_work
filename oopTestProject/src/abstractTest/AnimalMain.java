package abstractTest;

public class AnimalMain {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal cat = new Cat();
        dog.speak();
        dog.hello();

        cat.speak();
    }
}
