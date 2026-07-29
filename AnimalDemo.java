class Animal {
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Dog says: Woof Woof");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Cat says: Meow");
    }
}

class Cow extends Animal {
    @Override
    void makeSound() {
        System.out.println("Cow says: Moo");
    }
}

public class AnimalDemo {
    public static void main(String[] args) {

        Animal a;

        a = new Dog();
        a.makeSound();

        a = new Cat();
        a.makeSound();

        a = new Cow();
        a.makeSound();
    }
}