class Animal {
    void eat() { System.out.println("Animal eats."); }
    void sleep() { System.out.println("Animal sleeps."); }
}

class Dog extends Animal {
    void bark() { System.out.println("Dog barks."); }
}

public class Question4 {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.sleep();
        dog.bark();
    }
}
