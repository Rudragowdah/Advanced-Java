package InterfaceInJava;

//abstract class A {
//    public abstract void show();
//    public abstract void config();
//}

// Now think of the above abstract class where we have only abstract method,
// To do that so, we have an option of using the interface.
// In Interface, every Function is public and abstract by default.

interface A {

    int age = 24;
    String area = "Bengaluru";

    // Here we can create the variables in interface but they will be final and static by default.
    // So they cannot be changes and they can be directly called by Interface Name.
    // This is because the Interface is just a Template or design,
    // so they cant have objects, Since they dont have objects, they will not have memory. (Objects will be present in heap memory.)
    // Since they dont have memory, They cannot have non final variables.


    void show();
    void config(); // No Need of using public and abstract keyword, that will be default.
}

class B implements A {
    public void show() {
        System.out.println("In show");
    }
    public void config() {
        System.out.println("In config");
    }
}

// Now if you dont want to implement both the methods, then the Class B also Becomes the Abstract class as below.

//abstract class B implements A {
//    public void show() {
//        System.out.println("In show");
//    }
//
//}


public class InterfaceInJava {
    public static void main(String[] args) {
        A obj;
        obj = new B();
        obj.show();
        obj.config();

    }
}
