public class Driver {
    String name;
    String license;

    public Driver(String n, String lic) {
        name = n;
        license = lic;
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " (License: " + license + ")");
    }

    public String getName() {
        return name;
    }

    public String getLicense() {
        return license;
    }
}