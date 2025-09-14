class Parent {
    protected void protect() {
        System.out.println("I'm inside protected method");
    }
}

class Child extends Parent {
    private void privateMethod() {
        System.out.println("I'm inside private method");
    }

    public void accessMethods() {
        protect(); // Accessing protected method from Parent
        privateMethod(); // Accessing private method within same class
    }
}

public class d {
    public static void main(String[] args) {
        Child kid = new Child();
        // kid.privateMethod(); // Not accessible outside class

        kid.accessMethods(); // Access through public method
        System.out.println("Hello world!");
    }
}
