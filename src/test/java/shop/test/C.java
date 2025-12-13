package shop.test;

interface A {
    public default void show() {
        System.out.println("Show method from Interface A");
    }
}

interface B {
    default void show() {
        System.out.println("Show method from Interface B");
    }
}

class C implements A, B {

    @Override
    public void show() {
    	
        System.out.println("Resolving conflict...");
        A.super.show();
        B .super.show();
    }
    
    public static void main(String[] args) {
    C c =    new C();
    c.show();
   
    }
}
