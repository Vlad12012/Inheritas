
class Father {
    String name;
    int age;

    void display(String name) {
        System.out.println("Name: " + name);
    }
}

class Child extends Father {

    void Son(int age) {
        this.age = age;
        System.out.println("Age: " + age);
    }
}

class Main {
    public static void main(String[] args) {
        Child child = new Child();
        child.display("John");
        child.Son(10);
    }
}