public abstract class Vehicle {
    String brand;
    int year;

    public Vehicle(String b, int y) {
        brand = b;
        year = y;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + ", Year: " + year);
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }
}