
class Car {
    String owner;
String brandName;
String serialNumber;
    double fuel;
    Car(String owner, String brandName,
        String serialNumber, double fuel) {
        this.owner = owner;
       this.brandName = brandName;
      this.serialNumber = serialNumber;
        this.fuel = fuel;
    }
    void start() {
        System.out.println("Car Started");
    }
    void stop() {
        System.out.println("Car Stopped");
    }
    void checkFuel() {
        System.out.println("Fuel: " + fuel + " Liter");
    }
}
public class cardemo {
    public static void main(String[] args) {
        Car car = new Car("Rahim", "Toyota",
                        "ABC123", 20);
        car.start();
     car.checkFuel();
    car.stop();
    }
}
