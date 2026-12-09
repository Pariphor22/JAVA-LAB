class Animal {
    void makeSound() { System.out.println("Animal makes a sound."); }
}

class Dog extends Animal {
    @Override
    void makeSound() { System.out.println("Dog barks."); }
}

class Cat extends Animal {
    @Override
    void makeSound() { System.out.println("Cat meows."); }
}

public class Question13 {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        dog.makeSound();
        cat.makeSound();
    }
}
