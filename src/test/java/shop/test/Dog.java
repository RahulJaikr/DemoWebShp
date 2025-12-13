package shop.test;

abstract class Animal {
    Animal() {
        System.out.println("Animal constructor called");
    }
}

class Test extends Animal {
    Test() {
        System.out.println("Dog constructor called");
    }
}

public class Dog {
    public static void main(String[] args) {
        new Test();
    }
}



