public class Car extends Vehicle {
    int doors;
    String fuel;

    public Car(String b, int y, int d, String f) {
        super(b, y);
        doors = d;
        fuel = f;
    }

    public void startEngine() {
        System.out.println("Car engine starting...");
    }

    public void stopEngine() {
        System.out.println("Car engine stopping...");
    }

    public int getDoors() {
        return doors;
    }

    public String getFuel() {
        return fuel;
    }

    public void displayInfo() {
        System.out.println("Car: " + getBrand() + ", Year: " + getYear() + ", Doors: " + doors + ", Fuel: " + fuel);
    }
}