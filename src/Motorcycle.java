public class Motorcycle extends Vehicle {
    boolean hasSidecar;

    public Motorcycle(String b, int y, boolean sidecar) {
        super(b, y);
        hasSidecar = sidecar;
    }

    public void startEngine() {
        System.out.println("Motorcycle engine: Brrrrr!");
    }

    public void stopEngine() {
        System.out.println("Motorcycle engine stopped");
    }

    public boolean getHasSidecar() {
        return hasSidecar;
    }

    public void displayInfo() {
        String sidecarInfo = hasSidecar ? "with sidecar" : "no sidecar";
        System.out.println("Motorcycle: " + getBrand() + ", Year: " + getYear() + ", " + sidecarInfo);
    }
}