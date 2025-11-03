// Base class
class Animal {
    void makeSound() {
        System.out.println("Animals make different sounds");
    }
}

// Derived class (Inheritance)
class Dog extends Animal {
    // Method Overriding
    @Override
    void makeSound() {
        System.out.println("The dog barks: Woof Woof!");
    }
}

// Another Derived class
class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("The cat meows: Meow Meow!");
    }
}

// Main class
public class OOPDemo {
    public static void main(String[] args) {
        // Create objects
        Animal genericAnimal = new Animal();
        Dog dog = new Dog();
        Cat cat = new Cat();

        // Demonstrate polymorphism
        System.out.println("=== Demonstrating OOP Concepts ===\n");

        genericAnimal.makeSound();  // Base class method
        dog.makeSound();             // Overridden in Dog
        cat.makeSound();             // Overridden in Cat

        // Polymorphic behavior
        System.out.println("\n=== Using Polymorphism ===");
        Animal animalRef;

        animalRef = dog;
        animalRef.makeSound(); // Calls Dog's version

        animalRef = cat;
        animalRef.makeSound(); // Calls Cat's version
    }
}
