# Vehicle System

## About

This is a simple vehicle program. It has Cars, Motorcycles, and Trucks.
Each vehicle can start and stop engine. The program shows info about vehicles and drivers.
It uses basic Java classes, objects, arrays, and inheritance.

## Classes

### Vehicle

* Fields: brand, year
* Methods: startEngine(), stopEngine(), displayInfo()

### Car

* Fields: doors, fuel
* Inherits from Vehicle
* Methods: startEngine(), stopEngine(), displayInfo(), getDoors(), getFuel()

### Motorcycle

* Field: hasSidecar
* Inherits from Vehicle
* Methods: startEngine(), stopEngine(), displayInfo(), getHasSidecar()

### Truck

* Fields: capacity, axles
* Inherits from Vehicle
* Methods: startEngine(), stopEngine(), displayInfo(), getCapacity(), getAxles()

### Driver

* Fields: name, license
* Methods: displayDriverInfo(), getName(), getLicense()

### Main

* Creates objects of Car, Motorcycle, Truck, and Driver
* Puts vehicles in an array
* Uses a loop to start engines, show info, show drivers, stop engines

## How to Run

1. Put all .java files in the same folder
2. Open terminal in that folder
3. Compile:

```
javac *.java
```

4. Run:

```
java Main
```

## Screenshot

![Result](docs/screenshots/output.png)

## Thoughts

This project is easy but teaches important things.
I learned about classes, objects, inheritance, and arrays of objects.
It was useful to make start and stop engine methods for each vehicle.
Using Driver with vehicles was a little tricky but I managed.