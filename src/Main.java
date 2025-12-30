public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("John", "DL123");
        Driver driver2 = new Driver("Emma", "DL456");

        Car car = new Car("Toyota", 2022, 4, "Gasoline");
        Motorcycle bike = new Motorcycle("Harley", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 15.5, 3);

        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = car;
        vehicles[1] = bike;
        vehicles[2] = truck;

        System.out.println("=== VEHICLE SYSTEM START ===");

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("\n--- Vehicle " + (i+1) + " ---");
            vehicles[i].startEngine();
            vehicles[i].displayInfo();

            if (i == 0 || i == 2) {
                driver1.displayDriverInfo();
            } else {
                driver2.displayDriverInfo();
            }

            vehicles[i].stopEngine();
        }

        System.out.println("\n=== SYSTEM END ===");
    }
}