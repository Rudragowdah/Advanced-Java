package AbstractKeyword;

abstract class Car {
    public abstract void drive();

    public abstract void fly();

    public void playMusic() {
        System.out.println("Playing music");
    }
}

//class WagonR extends Car { // This throws error because the fly method is not implemented
//      // If you dont want to implement all the abstract methods then this class also becomes the Abstract Class
//    public void drive() {
//        System.out.println("Driving wagon");
//    }
//
//}

abstract class WagonR extends Car {
    public void drive() {
        System.out.println("Driving wagon");
    }

}

class UpdatedWagonR extends WagonR {

    @Override
    public void fly() {
        System.out.println("Flying wagon");
    }
}



public class AbstractKeyword {
    public static void main(String[] args) {
        Car car = new UpdatedWagonR();
        car.drive();
        car.fly();
        car.playMusic();
    }
}