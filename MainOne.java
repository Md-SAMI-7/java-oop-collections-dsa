import java.util.*;

// Define an interface
interface Soundable {
    void makeSound();
}

// Define a parent class (with inheritance)
class Animal {
    // Private member variable
    private String name;

    // Constructor
    public Animal(String name) {
        this.name = name;
    }

    // Public method with access modifier
    public void introduce() {
        System.out.println("I am an animal named " + name);
    }

    // Public method
    public void eat() {
        System.out.println("Animal is eating...");
    }
}

// Define a subclass that extends the parent class (with inheritance)
class Dog extends Animal implements Soundable, Cloneable {
    // Constructor
    public Dog(String name) {
        super(name);
    }

    // Overriding method
    @Override
    public void makeSound() {
        System.out.println("Dog barks");
    }

    // Overriding method
    @Override
    public void eat() {
        System.out.println("Dog is eating bones...");
    }

    // Overriding the clone method to enable cloning
    @Override
    protected Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}

// Define another subclass that extends the parent class (with inheritance)
class Cat extends Animal implements Soundable {
    // Constructor
    public Cat(String name) {
        super(name);
    }

    // Overriding method
    @Override
    public void makeSound() {
        System.out.println("Cat meows");
    }
}

// Define a nested class (non-static)
class Outer {
    private int x = 10;

    // Non-static nested class
    class Inner {
        public void display() {
            System.out.println("Value of x: " + x);
        }
    }
}

// Define a nested class (static)
class OuterStatic {
    private static int y = 20;

    // Static nested class
    static class InnerStatic {
        public void display() {
            System.out.println("Value of y: " + y);
        }
    }
}

public class MainOne {
    public static void main(String[] args) {
        // Control statements
        int num = 10;
        if (num > 0) {
            System.out.println("The number is positive.");
        } else if (num < 0) {
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }

        // Implementing arrays
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Array elements:");
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Variable and access modifier
        Dog dog = new Dog("Buddy");
        dog.introduce();
        dog.eat();

        // Abstraction and polymorphism
        Animal cat = new Cat("Whiskers");
        cat.introduce();
        cat.eat();

        // Object cloning
        Dog anotherDog = new Dog("Max");
        Dog clonedDog = (Dog) anotherDog.clone();
        if (clonedDog != null) {
            clonedDog.introduce();
        }

        // Interface
        Dog myDog = new Dog("Rocky");
        myDog.makeSound();

        // Nested classes
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.display();

        OuterStatic.InnerStatic innerStatic = new OuterStatic.InnerStatic();
        innerStatic.display();

        // Exception handling
        try {
            int result = 10 / 0; // Division by zero
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Collections: ArrayList, List, HashSet, HashMap, Iterator
        List<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        System.out.println("ArrayList:");
        for (String language : list) {
            System.out.println(language);
        }

        Set<String> set = new HashSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Orange");

        System.out.println("HashSet:");
        for (String fruit : set) {
            System.out.println(fruit);
        }

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");

        System.out.println("HashMap:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
