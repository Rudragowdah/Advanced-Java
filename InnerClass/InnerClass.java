package InnerClass;

class A {
    int age;

    public void   show(){
        System.out.println("show");
    }

    static class B {
        public void config(){
            System.out.println("config");
        }
    }
}

public class InnerClass {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();

        // A.B obj1 = obj.new B(); // This will only work when the Class B is Not Static, Because the Static Class Cannot be Called by Object.
         A.B obj1 = new A.B(); // This will work only if the Class B is static
        obj1.config();

        // Note: We Cant make the Outer class as static, we can make only the Inner class as static.
    }
}
