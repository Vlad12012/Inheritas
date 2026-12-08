class Animal {
    String food;

    void eat( String food) {
        System.out.println("Eating " + food);
    }
}

class Dog extends Animal {
    String breed;

    void bark() {
        System.out.println("Woof! Woof!");
    }
}

class Fish extends Animal {
    void swim() {
        System.out.println("Swimming in water");
    }
}

class Bird extends Animal {
    void fly() {
        System.out.println("Flying in the sky");
    }
}

class Activity2 {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat("dog food");
        dog.bark();

        Fish fish = new Fish();
        fish.eat("plankton");
        fish.swim();

        Bird bird = new Bird();
        bird.eat("seeds");
        bird.fly();
    }
}
