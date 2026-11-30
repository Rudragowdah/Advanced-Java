package AnonymousInnerClass;

class A {
    public void show() {
        System.out.println("In Show");
    }
}

public class AnonymousInnerClass {
    public static void main(String[] args) {
        A obj = new A() {
            public void show() {
                System.out.println("In New show");
            }
        };
        // Now this is a Anonymous Class.
        obj.show();
    }
}
