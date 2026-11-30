package AbstractAndAnonymousInnerClass;

abstract class A {
    public abstract void show();
    public abstract void config();
}

public class AbstractAndAnonymousInnerClass {
    public static void main(String[] args) {
        A obj = new A() {
            public void show() {
                System.out.println("In show");
            }
            public void config() {
                System.out.println("In config");
            }
        };
        // This is the example of Abstract and Anonymous Inner Class,
        // where instead of extending the abstract class and creating the class,
        // we use the Abstract class as anonymous class.

        obj.show();
        obj.config();
    }
}
