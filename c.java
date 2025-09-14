public class Parent {
    public void sayHello() {
        System.out.println("Hello from Parent");
    }
}

class Child extends Parent {
    @Override
    public void sayHello() {
        System.out.println("Hello from Child");
    }
}

public class c {
    public static void main(String[] args) {
        Parent p = new Child();   // For calling hello from Child
        // Parent p = new Parent();  // For calling hello from Parent
        p.sayHello();
    }
} 
