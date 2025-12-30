public class Truck extends Vehicle {
    double capacity;
    int axles;

    public Truck(String b, int y, double cap, int ax) {
        super(b, y);
        capacity = cap;
        axles = ax;
    }

    public void startEngine() {
        System.out.println("TRUCK ENGINE: RUMBLE RUMBLE!");
    }

    public void stopEngine() {
        System.out.println("Truck engine off");
    }

    public double getCapacity() {
        return capacity;
    }

    public int getAxles() {
        return axles;
    }

    public void displayInfo() {
        System.out.println("Truck: " + getBrand() + ", Year: " + getYear() + ", Capacity: " + capacity + " tons, Axles: " + axles);
    }
}